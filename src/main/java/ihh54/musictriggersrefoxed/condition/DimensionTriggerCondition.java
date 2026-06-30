package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public record DimensionTriggerCondition(ResourceKey<Level> dimension) implements TriggerCondition {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "dimension");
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
