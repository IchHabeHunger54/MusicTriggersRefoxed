package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.resources.Identifier;

import java.util.Arrays;
import java.util.List;

/// Trigger condition that ANDs other [TriggerCondition]s together.
///
/// @param conditions The [TriggerCondition]s to AND together.
public record AndTriggerCondition(List<TriggerCondition> conditions) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("and");
    public static final MapCodec<AndTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.listOf().fieldOf("conditions").forGetter(AndTriggerCondition::conditions)
    ).apply(inst, AndTriggerCondition::new));

    public AndTriggerCondition(TriggerCondition... conditions) {
        this(Arrays.asList(conditions));
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return conditions.stream().allMatch(TriggerCondition::test);
    }
}
