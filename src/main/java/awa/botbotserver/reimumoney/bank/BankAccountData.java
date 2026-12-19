package awa.botbotserver.reimumoney.bank;

import com.mojang.serialization.Codec;
import awa.botbotserver.reimumoney.MoneyMod;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BankAccountData extends SavedData {
    public static final Codec<BankAccountData> CODEC = Codec.unboundedMap(Codec.STRING, Codec.LONG)
            .xmap(BankAccountData::fromMap, BankAccountData::toMap);
    private static final SavedDataType<BankAccountData> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(MoneyMod.MOD_ID, "bank"),
            BankAccountData::new,
            CODEC
    );

    private final BankLedger ledger = new BankLedger();

    public static BankAccountData get(ServerLevel level) {
        ServerLevel overworld = level.getServer().overworld();
        return overworld.getDataStorage().computeIfAbsent(TYPE);
    }

    private static BankAccountData fromMap(Map<String, Long> stored) {
        BankAccountData data = new BankAccountData();
        stored.forEach((key, balance) -> {
            if (balance <= 0) {
                return;
            }
            try {
                UUID playerId = UUID.fromString(key);
                data.ledger.credit(playerId, balance);
            } catch (IllegalArgumentException badKey) {
                // 损坏的账号键跳过 其他玩家余额仍可读取
            }
        });
        return data;
    }

    private static Map<String, Long> toMap(BankAccountData data) {
        Map<String, Long> stored = new HashMap<>();
        data.ledger.entries().forEach((playerId, balance) ->
                stored.put(playerId.toString(), balance));
        return stored;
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
