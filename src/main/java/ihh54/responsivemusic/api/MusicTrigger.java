package ihh54.responsivemusic.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.RandomSource;

import java.util.List;

/// Defines a music trigger.
///
/// @param locations         A list of [Identifier]s, representing the sound(s) that may be played by the trigger. If its size is greater than 1, a sound will be chosen randomly.
/// @param volume            The volume at which the sound is played. Defaults to 1.
/// @param pitch             The pitch at which the sound is played. Defaults to 1.
/// @param fadeOut           The fade-out speed to use, per client tick. Must be greater than 0. Use 1 or greater to cut off immediately. Defaults to [MusicTrigger#DEFAULT_FADE_OUT].
/// @param priority          The priority of the trigger. Higher priority will be preferred over lower priority. Defaults to 0.
/// @param playingConditions A list of [TriggerCondition]s to check to see if the trigger passes and a sound is played. All conditions must pass for the trigger to pass. If empty, the trigger always passes.
public record MusicTrigger(List<Identifier> locations, float volume, float pitch, float fadeOut, float priority, List<TriggerCondition> playingConditions) {
    /// The default value of [MusicTrigger#fadeOut].
    public static final float DEFAULT_FADE_OUT = 0.01f;
    /// The [Codec] of the class.
    public static final Codec<MusicTrigger> CODEC = RecordCodecBuilder.create(inst -> inst.group(
        Identifier.CODEC.listOf(1, Integer.MAX_VALUE).fieldOf("locations").forGetter(MusicTrigger::locations),
        Codec.FLOAT.optionalFieldOf("volume", 1f).forGetter(MusicTrigger::volume),
        Codec.FLOAT.optionalFieldOf("pitch", 1f).forGetter(MusicTrigger::pitch),
        ExtraCodecs.POSITIVE_FLOAT.optionalFieldOf("fade_out", DEFAULT_FADE_OUT).forGetter(MusicTrigger::fadeOut),
        Codec.FLOAT.optionalFieldOf("priority", 0f).forGetter(MusicTrigger::priority),
        TriggerCondition.CODEC.listOf().optionalFieldOf("playing_conditions", List.of()).forGetter(MusicTrigger::playingConditions)
    ).apply(inst, MusicTrigger::new));

    /// Tests if the trigger passes.
    ///
    /// @return Whether the trigger passes.
    public boolean test() {
        return playingConditions
            .stream()
            .allMatch(TriggerCondition::test);
    }

    /// Creates a new [MusicSoundInstance] from the trigger. If [MusicTrigger#locations] has a size greater than one, the provided [RandomSource] will be used to randomly select an entry.
    ///
    /// @param random The [RandomSource] to use if needed.
    /// @return A new [MusicSoundInstance] based on the trigger.
    public MusicSoundInstance createSoundInstance(RandomSource random) {
        return new MusicSoundInstance(locations.size() == 1 ? locations.getFirst() : locations.get(random.nextInt(locations.size())), volume, pitch, fadeOut);
    }
}
