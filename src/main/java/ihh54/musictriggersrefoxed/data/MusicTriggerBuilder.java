package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTrigger;
import ihh54.musictriggersrefoxed.condition.TriggerCondition;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;

public class MusicTriggerBuilder {
    final Identifier id;
    private final List<Identifier> locations = new ArrayList<>();
    private final List<TriggerCondition> playingConditions = new ArrayList<>();
    private Float volume;
    private Float pitch;
    private Float fadeOut;
    private Float priority;

    MusicTriggerBuilder(Identifier id, Identifier location) {
        this.id = id;
        locations.add(location);
    }

    public MusicTriggerBuilder location(Identifier location) {
        locations.add(location);
        return this;
    }

    public MusicTriggerBuilder priority(float priority) {
        this.priority = priority;
        return this;
    }

    public MusicTriggerBuilder volume(float volume) {
        this.volume = volume;
        return this;
    }

    public MusicTriggerBuilder pitch(float pitch) {
        this.pitch = pitch;
        return this;
    }

    public MusicTriggerBuilder fadeOut(float fadeOut) {
        this.fadeOut = fadeOut;
        return this;
    }

    public MusicTriggerBuilder condition(TriggerCondition condition) {
        playingConditions.add(condition);
        return this;
    }


    MusicTrigger build() {
        return new MusicTrigger(locations,
            volume == null ? 1 : volume,
            pitch == null ? 1 : pitch,
            fadeOut == null ? MusicTrigger.DEFAULT_FADE_OUT : fadeOut,
            priority == null ? 0 : priority,
            playingConditions);
    }
}
