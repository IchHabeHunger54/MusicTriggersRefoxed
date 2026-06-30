package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import ihh54.musictriggersrefoxed.condition.IsMainMenuTriggerCondition;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.function.UnaryOperator;

public class MtrMusicTriggerResourcePackProvider extends MusicTriggerResourcePackProvider {
    public MtrMusicTriggerResourcePackProvider(GatherDataEvent event) {
        super(event, MusicTriggersRefoxed.MOD_ID);
    }

    @Override
    protected void generate() {
        add("overworld_day", "Scott Lloyd Shelly - Overworld Day",
            UnaryOperator.identity(),
            SoundDefinition.Sound::stream,
            trigger -> trigger.condition(IsMainMenuTriggerCondition.INSTANCE));
    }
}
