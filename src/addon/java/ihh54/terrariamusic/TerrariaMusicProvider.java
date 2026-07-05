package ihh54.terrariamusic;

import ihh54.responsivemusic.api.MusicTriggerBuilder;
import ihh54.responsivemusic.api.MusicTriggerResourcePackProvider;
import ihh54.responsivemusic.api.conditions.BiomeTriggerCondition;
import ihh54.responsivemusic.api.conditions.DaytimeTriggerCondition;
import ihh54.responsivemusic.api.conditions.DimensionTriggerCondition;
import ihh54.responsivemusic.api.conditions.HeightTriggerCondition;
import ihh54.responsivemusic.api.conditions.MainMenuTriggerCondition;
import ihh54.responsivemusic.api.conditions.NotTriggerCondition;
import ihh54.responsivemusic.api.conditions.OrTriggerCondition;
import ihh54.responsivemusic.api.conditions.UnderwaterTriggerCondition;
import ihh54.responsivemusic.api.conditions.WeatherTriggerCondition;
import ihh54.responsivemusic.api.conditions.WinScreenTriggerCondition;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jspecify.annotations.NullMarked;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.UnaryOperator;

@EventBusSubscriber(modid = "terrariamusic")
@NullMarked
public final class TerrariaMusicProvider extends MusicTriggerResourcePackProvider {
    TerrariaMusicProvider(GatherDataEvent event) {
        super(event, "terrariamusic", "Adds responsive music from the game Terraria by Re-Logic.", true);
    }

    @Override
    protected void generate(HolderLookup.Provider provider) {
        add(List.of(
                "title_screen",
                "Scott Lloyd Shelly - Title Screen",
                "the_journey_begins",
                "Scott Lloyd Shelly - The Journey Begins",
                "alt_title",
                "Scott Lloyd Shelly - Alt Title"),
            trigger -> trigger
                .priority(100)
                .condition(MainMenuTriggerCondition.INSTANCE));
        add("journeys_end_credits", "Scott Lloyd Shelly - Journey's End - Credits", trigger -> trigger
            .priority(100)
            .condition(WinScreenTriggerCondition.INSTANCE));
        add(List.of(
                "underground", "Scott Lloyd Shelly - Underground",
                "alternate_underground", "Scott Lloyd Shelly - Alternate Underground"),
            trigger -> trigger
                .priority(30)
                .condition(new DimensionTriggerCondition(Level.OVERWORLD))
                .condition(new HeightTriggerCondition(Optional.empty(), Optional.of(56.)))
                .condition(new OrTriggerCondition(
                    new HeightTriggerCondition(Optional.empty(), Optional.of(24.)),
                    new NotTriggerCondition(UnderwaterTriggerCondition.INSTANCE),
                    new NotTriggerCondition(biomeTriggerCondition(Tags.Biomes.IS_OCEAN)))));
        add("jungle_night", "Scott Lloyd Shelly - Jungle Night", trigger -> trigger
            .priority(25)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_JUNGLE))
            .condition(new DaytimeTriggerCondition(13500, 22500)));
        add("ocean_night", "Scott Lloyd Shelly - Ocean Night", trigger -> trigger
            .priority(25)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_OCEAN))
            .condition(new DaytimeTriggerCondition(13500, 22500)));
        add("jungle", "Scott Lloyd Shelly - Jungle", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_JUNGLE)));
        add("ocean", "Scott Lloyd Shelly - Ocean", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_OCEAN)));
        add("ice", "Scott Lloyd Shelly - Ice", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_ICY))
            .condition(new NotTriggerCondition(biomeTriggerCondition(Tags.Biomes.IS_OCEAN))));
        add("desert", "Scott Lloyd Shelly - Desert", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_DESERT)));
        add("mushrooms", "Scott Lloyd Shelly - Mushrooms", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_MUSHROOM)));
        add("crimson", "Scott Lloyd Shelly - Crimson", trigger -> trigger
            .priority(20)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_NETHER_FOREST)));
        add("morning_rain", "Scott Lloyd Shelly - Morning Rain", trigger -> trigger
            .priority(15)
            .condition(new WeatherTriggerCondition(WeatherTriggerCondition.Weather.RAIN))
            .condition(new DaytimeTriggerCondition(22500, 24000)));
        add("rain", "Scott Lloyd Shelly - Rain", trigger -> trigger
            .priority(10)
            .condition(new WeatherTriggerCondition(WeatherTriggerCondition.Weather.RAIN)));
        add("storm", "Scott Lloyd Shelly - Storm", trigger -> trigger
            .priority(10)
            .condition(new WeatherTriggerCondition(WeatherTriggerCondition.Weather.THUNDER)));
        add("high_wind", "Scott Lloyd Shelly - High Wind", trigger -> trigger
            .priority(10)
            .condition(biomeTriggerCondition(Tags.Biomes.IS_MOUNTAIN))
            .condition(new NotTriggerCondition(new DaytimeTriggerCondition(13500, 22500)))
            .condition(new WeatherTriggerCondition(WeatherTriggerCondition.Weather.CLEAR)));
        add("overworld_night", "Scott Lloyd Shelly - Overworld Night", trigger -> trigger
            .priority(5)
            .condition(new DimensionTriggerCondition(Level.OVERWORLD))
            .condition(new DaytimeTriggerCondition(13500, 22500)));
        add("overworld_day", "Scott Lloyd Shelly - Overworld Day", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.OVERWORLD)));
        add("corruption", "Scott Lloyd Shelly - Corruption", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.END)));
        add("underworld", "Scott Lloyd Shelly - Underworld", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.NETHER)));
        //TODO Boss 2: Wither
        //TODO Boss 3: Ender Dragon
        //TODO Goblin Army: Raid
        //TODO Town Day: Day and Village
        //TODO Town Night: Night and Village
    }

    private void add(String name, String displayName, UnaryOperator<MusicTriggerBuilder> builder) {
        add(name, displayName, UnaryOperator.identity(), SoundDefinition.Sound::stream, builder);
    }

    private void add(List<String> soundsAndDisplayNames, UnaryOperator<MusicTriggerBuilder> builder) {
        add(soundsAndDisplayNames, UnaryOperator.identity(), SoundDefinition.Sound::stream, builder);
    }

    @SafeVarargs
    private BiomeTriggerCondition biomeTriggerCondition(TagKey<Biome>... biomes) {
        return new BiomeTriggerCondition(Arrays.stream(biomes)
            .map(TagKey::location)
            .map(Identifier::toString)
            .map(e -> "#" + e)
            .toList());
    }

    @SubscribeEvent
    private static void gatherData(GatherDataEvent.Client event) {
        new TerrariaMusicProvider(event);
    }
}
