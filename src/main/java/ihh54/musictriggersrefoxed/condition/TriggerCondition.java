package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;

import java.util.Objects;
import java.util.Optional;

public interface TriggerCondition {
    Codec<TriggerCondition> CODEC = Identifier.CODEC.comapFlatMap(
        id -> Optional.ofNullable(TriggerConditionRegistry.get(id))
            .map(DataResult::success)
            .orElseGet(() -> DataResult.error(() -> "Unknown trigger condition: " + id)),
        TriggerCondition.Type::id
    ).dispatch(condition -> Objects.requireNonNull(TriggerConditionRegistry.get(condition.id())), Type::codec);

    Identifier id();

    boolean test();

    record Type(Identifier id, MapCodec<? extends TriggerCondition> codec) {
    }
}
