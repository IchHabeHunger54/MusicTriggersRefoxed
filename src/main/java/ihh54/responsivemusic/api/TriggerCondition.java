package ihh54.responsivemusic.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;

import java.util.Objects;
import java.util.Optional;

/// Superinterface for trigger conditions.
public interface TriggerCondition {
    /// The dispatching code for trigger conditions.
    Codec<TriggerCondition> CODEC = Identifier.CODEC.comapFlatMap(
        id -> Optional.ofNullable(TriggerConditionRegistry.get(id))
            .map(DataResult::success)
            .orElseGet(() -> DataResult.error(() -> "Unknown trigger condition: " + id)),
        TriggerCondition.Type::id
    ).dispatch(condition -> Objects.requireNonNull(TriggerConditionRegistry.get(condition.id())), Type::codec);

    /// @return The [Identifier] of the trigger condition. Must match the corresponding [Type#id()].
    Identifier id();

    /// Tests the trigger condition. Get any required context from the static game instance.
    boolean test();

    /// Record used for identification in the [TriggerConditionRegistry].
    ///
    /// @param id    The [Identifier] of the trigger condition. Must match the corresponding [TriggerCondition#id()].
    /// @param codec The [MapCodec] of the trigger condition.
    record Type(Identifier id, MapCodec<? extends TriggerCondition> codec) {
    }
}
