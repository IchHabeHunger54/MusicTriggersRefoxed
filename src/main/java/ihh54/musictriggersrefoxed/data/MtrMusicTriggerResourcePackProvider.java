package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import ihh54.musictriggersrefoxed.condition.DimensionTriggerCondition;
import ihh54.musictriggersrefoxed.condition.MainMenuTriggerCondition;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;

public class MtrMusicTriggerResourcePackProvider extends MusicTriggerResourcePackProvider {
    public MtrMusicTriggerResourcePackProvider(GatherDataEvent event) {
        super(event, MusicTriggersRefoxed.MOD_ID);
    }

    @Override
    protected void generate() {
        add("title_screen", "Scott Lloyd Shelly - Title Screen", trigger -> trigger
            .priority(100)
            .condition(MainMenuTriggerCondition.INSTANCE));
        add("overworld_day", "Scott Lloyd Shelly - Overworld Day", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.OVERWORLD)));
        add("corruption", "Scott Lloyd Shelly - Corruption", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.END)));
        add("underworld", "Scott Lloyd Shelly - Underworld", trigger -> trigger
            .condition(new DimensionTriggerCondition(Level.NETHER)));
        //TODO Overworld Day: Daytime
        //TODO Overworld Night: Nighttime
        //TODO Underground: y < 56
        //TODO Jungle: Day and Biome #c:is_jungle
        //TODO Corruption: End
        //TODO Boss 2: Wither
        //TODO Boss 3: Ender Dragon
        //TODO Ocean: Day and Biome #c:is_ocean
        //TODO Rain: Weather Rain
        //TODO Alternate Day: Daytime
        //TODO Mushrooms: Biome #c:is_mushroom
        //TODO Crimson: Biome Crimson Forest or Warped Forest
        //TODO Ice: Biome #c:is_cold
        //TODO Alternate Underground: y < 56
        //TODO Goblin Army: Raid
        //TODO Underworld: Nether
        //TODO Desert: Biome #c:is_desert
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
}
