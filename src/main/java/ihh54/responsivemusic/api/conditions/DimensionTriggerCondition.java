package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/// Trigger condition that checks the current dimension.
///
/// @param dimension The dimension to check for.
public record DimensionTriggerCondition(ResourceKey<Level> dimension) implements TriggerCondition {
    public static final Identifier ID = ResponsiveMusic.id("dimension");
    public static final MapCodec<DimensionTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        ResourceKey.codec(Registries.DIMENSION).fieldOf("dimension").forGetter(DimensionTriggerCondition::dimension)
    ).apply(inst, DimensionTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Level level = Minecraft.getInstance().level;
        return level != null && level.dimension() == dimension;
    }
}
