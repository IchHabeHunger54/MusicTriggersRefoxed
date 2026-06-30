package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTrigger;
import net.minecraft.resources.Identifier;

//TODO
public class MusicTriggerBuilder {
    final Identifier id;
    private final MusicTrigger trigger;

    MusicTriggerBuilder(Identifier id, MusicTrigger trigger) {
        this.id = id;
        this.trigger = trigger;
    }

    MusicTrigger build() {
        return trigger;
    }
}
