package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.resources.Identifier;

import java.util.Arrays;
import java.util.List;

/// Trigger condition that ORs other [TriggerCondition]s together.
///
/// @param conditions The [TriggerCondition]s to OR together.
public record OrTriggerCondition(List<TriggerCondition> conditions) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("or");
    public static final MapCodec<OrTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.listOf().fieldOf("conditions").forGetter(OrTriggerCondition::conditions)
    ).apply(inst, OrTriggerCondition::new));

    public OrTriggerCondition(TriggerCondition... conditions) {
        this(Arrays.asList(conditions));
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return conditions.stream().anyMatch(TriggerCondition::test);
    }
}
