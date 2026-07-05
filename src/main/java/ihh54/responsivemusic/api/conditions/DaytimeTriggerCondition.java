package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;

import java.util.Optional;

/// Trigger condition that checks whether the level is within a certain daytime.
///
/// @param min The minimum daytime this condition matches.
/// @param max The maximum daytime this condition matches.
/// @implNote If both [min] and [max] are [Optional#empty()], the condition always matches.
public record DaytimeTriggerCondition(Optional<Integer> min, Optional<Integer> max) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("daytime");
    public static final MapCodec<DaytimeTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        Codec.INT.optionalFieldOf("min").forGetter(DaytimeTriggerCondition::min),
        Codec.INT.optionalFieldOf("max").forGetter(DaytimeTriggerCondition::max)
    ).apply(inst, DaytimeTriggerCondition::new));

    public DaytimeTriggerCondition(int min, int max) {
        this(Optional.of(min), Optional.of(max));
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Level level = Minecraft.getInstance().level;
        if (level == null || level.dimensionType().defaultClock().isEmpty()) return false;
        long time = level.getDefaultClockTime() % 24000;
        return min.map(e -> time >= e).orElse(true)
            && max.map(e -> time <= e).orElse(true);
    }
}
