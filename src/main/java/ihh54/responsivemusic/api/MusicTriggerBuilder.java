package ihh54.responsivemusic.api;

import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

/// Builder for a [MusicTrigger]. Create via [MusicTriggerProvider#builder(String, Identifier)].
public class MusicTriggerBuilder {
    final Identifier id;
    private final List<Identifier> locations = new ArrayList<>();
    private final List<TriggerCondition> playingConditions = new ArrayList<>();
    @Nullable
    private Float volume;
    @Nullable
    private Float pitch;
    @Nullable
    private Float fadeOut;
    @Nullable
    private Float priority;

    MusicTriggerBuilder(Identifier id, Identifier location) {
        this.id = id;
        locations.add(location);
    }

    /// Adds a sound [Identifier].
    ///
    /// @param location The sound [Identifier] to add.
    /// @return This builder, for chaining.
    public MusicTriggerBuilder location(Identifier location) {
        locations.add(location);
        return this;
    }

    /// Sets the priority of the trigger.
    ///
    /// @param priority The priority to set.
    /// @return This builder, for chaining.
    public MusicTriggerBuilder priority(float priority) {
        this.priority = priority;
        return this;
    }

    /// Sets the volume of the trigger.
    ///
    /// @param volume The volume to set.
    /// @return This builder, for chaining.
    public MusicTriggerBuilder volume(float volume) {
        this.volume = volume;
        return this;
    }

    /// Sets the pitch of the trigger.
    ///
    /// @param pitch The pitch to set.
    /// @return This builder, for chaining.
    public MusicTriggerBuilder pitch(float pitch) {
        this.pitch = pitch;
        return this;
    }

    /// Sets the fade-out speed of the trigger.
    ///
    /// @param fadeOut The fade-out speed to set.
    /// @return This builder, for chaining.
    public MusicTriggerBuilder fadeOut(float fadeOut) {
        this.fadeOut = fadeOut;
        return this;
    }

    /// Adds a [TriggerCondition] to the trigger.
    ///
    /// @param condition The [TriggerCondition] to add.
    /// @return This builder, for chaining.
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
