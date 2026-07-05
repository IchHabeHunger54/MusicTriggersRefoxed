package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.resources.Identifier;

/// Trigger condition that inverts the value of another [TriggerCondition].
///
/// @param condition The [TriggerCondition] to invert.
public record NotTriggerCondition(TriggerCondition condition) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("not");
    public static final MapCodec<NotTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.fieldOf("condition").forGetter(NotTriggerCondition::condition)
    ).apply(inst, NotTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return !condition.test();
    }
}
