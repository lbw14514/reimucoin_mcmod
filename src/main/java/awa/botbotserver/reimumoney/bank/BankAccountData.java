package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.MoneyMod;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BankAccountData extends SavedData {
    private static final Codec<CoinAmounts> AMOUNTS_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.LONG.optionalFieldOf("gold", 0L).forGetter(CoinAmounts::gold),
            Codec.LONG.optionalFieldOf("copper", 0L).forGetter(CoinAmounts::copper),
            Codec.LONG.optionalFieldOf("iron", 0L).forGetter(CoinAmounts::iron),
            Codec.LONG.optionalFieldOf("aluminum", 0L).forGetter(CoinAmounts::aluminum)
    ).apply(instance, CoinAmounts::new));
    public static final Codec<BankAccountData> CODEC = Codec.unboundedMap(Codec.STRING, AMOUNTS_CODEC)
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

    private static BankAccountData fromMap(Map<String, CoinAmounts> stored) {
        BankAccountData data = new BankAccountData();
        stored.forEach((key, amounts) -> {
            try {
                UUID playerId = UUID.fromString(key);
                for (CoinType type : CoinType.values()) {
                    long amount = amounts.amount(type);
                    if (amount > 0L) {
                        data.ledger.credit(playerId, type, amount);
                    }
                }
            } catch (IllegalArgumentException badKey) {
                // 损坏的账号键跳过 其他玩家余额仍可读取
            }
        });
        return data;
    }

    private static Map<String, CoinAmounts> toMap(BankAccountData data) {
        Map<String, CoinAmounts> stored = new HashMap<>();
        data.ledger.entries().forEach((playerId, amounts) -> stored.put(playerId.toString(), amounts));
        return stored;
    }

    public long balanceOf(UUID playerId, CoinType type) {
        return ledger.balanceOf(playerId, type);
    }

    public boolean credit(UUID playerId, CoinType type, long amount) {
        if (ledger.credit(playerId, type, amount)) {
            setDirty();
            return true;
        }
        return false;
    }

    public boolean debit(UUID playerId, CoinType type, long amount) {
        if (ledger.debit(playerId, type, amount)) {
            setDirty();
            return true;
        }
        return false;
    }
}
