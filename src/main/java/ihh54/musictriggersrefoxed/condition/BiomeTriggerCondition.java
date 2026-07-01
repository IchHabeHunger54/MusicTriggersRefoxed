package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.Minecraft;
import net.minecraft.core.HolderSet;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

public record BiomeTriggerCondition(HolderSet<Biome> biomes) implements TriggerCondition {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "biome");
    public static final MapCodec<BiomeTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        Biome.LIST_CODEC.fieldOf("biomes").forGetter(BiomeTriggerCondition::biomes)
    ).apply(inst, BiomeTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Minecraft mc = Minecraft.getInstance();
        Level level = mc.level;
        Player player = mc.player;
        return level != null && player != null && biomes.contains(level.getBiome(player.blockPosition()));
    }
}
