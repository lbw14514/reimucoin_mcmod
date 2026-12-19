package awa.botbotserver.reimumoney.bank;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.UUID;

public class BankAccountData extends SavedData {
    private static final String FILE_ID = "rumemoney_bank";
    private static final String BALANCES_TAG = "balances";
    private static final SavedData.Factory<BankAccountData> FACTORY =
            new SavedData.Factory<>(BankAccountData::new, BankAccountData::load);

    private final BankLedger ledger = new BankLedger();

    public static BankAccountData get(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(FACTORY, FILE_ID);
    }

    public static BankAccountData load(CompoundTag tag, HolderLookup.Provider registries) {
        BankAccountData data = new BankAccountData();
        CompoundTag stored = tag.getCompound(BALANCES_TAG);
        for (String key : stored.getAllKeys()) {
            try {
                UUID playerId = UUID.fromString(key);
                long balance = stored.getLong(key);
                if (balance > 0) {
                    data.ledger.credit(playerId, balance);
                }
            } catch (IllegalArgumentException badKey) {
                // 损坏的账号键跳过 其他玩家余额仍可读取
            }
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        CompoundTag stored = new CompoundTag();
        ledger.entries().forEach((playerId, balance) ->
                stored.putLong(playerId.toString(), balance));
        tag.put(BALANCES_TAG, stored);
        return tag;
    }

    public long balanceOf(UUID playerId) {
        return ledger.balanceOf(playerId);
    }

    public boolean credit(UUID playerId, long amount) {
        if (ledger.credit(playerId, amount)) {
            setDirty();
            return true;
        }
        return false;
    }

    public boolean debit(UUID playerId, long amount) {
        if (ledger.debit(playerId, amount)) {
            setDirty();
            return true;
        }
        return false;
    }
}
