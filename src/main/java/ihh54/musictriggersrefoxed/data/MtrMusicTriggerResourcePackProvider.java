package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import ihh54.musictriggersrefoxed.condition.BiomeTriggerCondition;
import ihh54.musictriggersrefoxed.condition.DimensionTriggerCondition;
import ihh54.musictriggersrefoxed.condition.MainMenuTriggerCondition;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Arrays;
import java.util.function.UnaryOperator;

public class MtrMusicTriggerResourcePackProvider extends MusicTriggerResourcePackProvider {
    public MtrMusicTriggerResourcePackProvider(GatherDataEvent event) {
        super(event, MusicTriggersRefoxed.MOD_ID);
    }

    @Override
    protected void generate(HolderLookup.Provider provider) {
        HolderLookup.RegistryLookup<Biome> biomes = provider.lookupOrThrow(Registries.BIOME);
        add("title_screen", "Scott Lloyd Shelly - Title Screen", trigger -> trigger
            .priority(100)
            .condition(MainMenuTriggerCondition.INSTANCE));
        add("ice", "Scott Lloyd Shelly - Ice", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_COLD_OVERWORLD)));
        add("desert", "Scott Lloyd Shelly - Desert", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_DESERT)));
        add("jungle", "Scott Lloyd Shelly - Jungle", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_JUNGLE)));
        add("ocean", "Scott Lloyd Shelly - Ocean", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_OCEAN)));
        add("mushrooms", "Scott Lloyd Shelly - Mushrooms", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_MUSHROOM)));
        add("high_wind", "Scott Lloyd Shelly - High Wind", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_MOUNTAIN)));
        add("crimson", "Scott Lloyd Shelly - Crimson", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_NETHER_FOREST)));
        add("overworld_day", "Scott Lloyd Shelly - Overworld Day", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.OVERWORLD)));
        add("corruption", "Scott Lloyd Shelly - Corruption", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.END)));
        add("underworld", "Scott Lloyd Shelly - Underworld", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.NETHER)));
        //TODO Overworld Day: Day and Overworld
        //TODO Overworld Night: Night and Overworld
        //TODO Underground: y < 56
        //TODO Jungle: Day and Biome #c:is_jungle
        //TODO Boss 2: Wither
        //TODO Boss 3: Ender Dragon
        //TODO Ocean: Day and Biome #c:is_ocean
        //TODO Rain: Weather Rain
        //TODO Alternate Day: Day and Overworld
        //TODO Alternate Underground: y < 56
        //TODO Goblin Army: Raid
        //TODO Jungle: Night and Biome #c:is_jungle
        //TODO Town Day: Day and Village
        //TODO High Wind: Day and Biome #c:is_mountain
        //TODO Storm: Thunderstorm
        //TODO Morning Rain: Early Day and Rain
        //TODO Ocean Night: Night and Biome #c:is_ocean
        //TODO Town Night: Night and Village
        //TODO Journey's End: Credits
    }

    private void add(String name, String displayName, UnaryOperator<MusicTriggerBuilder> builder) {
        add(name, displayName, UnaryOperator.identity(), SoundDefinition.Sound::stream, builder);
    }

    @SafeVarargs
    private BiomeTriggerCondition biomeTriggerCondition(TagKey<Biome>... biomes) {
        return new BiomeTriggerCondition(Arrays.stream(biomes)
            .map(TagKey::location)
            .map(Identifier::toString)
            .map(e -> "#" + e)
            .toList());
    }
}
