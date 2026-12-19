package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.ModMenus;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;

import java.util.UUID;

public class BankMenu extends AbstractContainerMenu {
    private static final int DATA_SLOTS = CoinType.values().length * 2;
    private final ContainerData data;

    public BankMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainerData(DATA_SLOTS));
    }

    private BankMenu(int containerId, Inventory inventory, ContainerData data) {
        super(ModMenus.BANK.get(), containerId);
        this.data = data;
        addDataSlots(data);
    }

    public static void open(ServerPlayer player, Component title) {
        player.openMenu(new SimpleMenuProvider(
                (containerId, inventory, opener) -> forPlayer(containerId, inventory, opener),
                title
        ));
    }

    private static BankMenu forPlayer(int containerId, Inventory inventory, Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            throw new IllegalStateException("银行菜单只能在服务端创建");
        }
        BankAccountData accounts = BankAccountData.get(serverPlayer.level());
        return new BankMenu(containerId, inventory, new AccountView(accounts, serverPlayer.getUUID()));
    }

    public long getAmount(CoinType type) {
        int index = type.ordinal() * 2;
        long low = Integer.toUnsignedLong(data.get(index));
        long high = Integer.toUnsignedLong(data.get(index + 1));
        return low | (high << 32);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return player.isAlive();
    }

    private static final class AccountView implements ContainerData {
        private final BankAccountData accounts;
        private final UUID owner;

        private AccountView(BankAccountData accounts, UUID owner) {
            this.accounts = accounts;
            this.owner = owner;
        }

        @Override
        public int get(int index) {
            if (index < 0 || index >= DATA_SLOTS) {
                return 0;
            }
            CoinType type = CoinType.values()[index / 2];
            long balance = accounts.balanceOf(owner, type);
            return (index & 1) == 0 ? (int) balance : (int) (balance >>> 32);
        }

        @Override
        public void set(int index, int value) {
            // 余额只能由管理员命令改 客户端数据槽回写不落账
        }

        @Override
        public int getCount() {
            return DATA_SLOTS;
        }
    }
}
