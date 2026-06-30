package ihh54.musictriggersrefoxed;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.resource.TriggerCondition;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ExtraCodecs;

import java.util.List;
import java.util.Optional;

public record MusicTrigger(Identifier location, Optional<Component> displayName, float priority, int minDelay, int maxDelay, List<TriggerCondition> playingConditions) {
    public static final Codec<MusicTrigger> CODEC = RecordCodecBuilder.create(inst -> inst.group(
        Identifier.CODEC.fieldOf("location").forGetter(MusicTrigger::location),
        ComponentSerialization.CODEC.optionalFieldOf("display_name").forGetter(MusicTrigger::displayName),
        Codec.FLOAT.optionalFieldOf("priority", 0f).forGetter(MusicTrigger::priority),
        ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("min_delay", 0).forGetter(MusicTrigger::minDelay),
        ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("max_delay", 0).forGetter(MusicTrigger::maxDelay)
    ).apply(inst, MusicTrigger::new));

    @SuppressWarnings("OptionalUsedAsFieldOrParameterType")
    private MusicTrigger(Identifier location, Optional<Component> displayName, float priority, int minDelay, int maxDelay) {
        this(location, displayName, priority, minDelay, maxDelay, List.of());
    }

    public boolean test() {
        return true; //TODO
    }

    public SoundInstance createSoundInstance() {
        return new SimpleSoundInstance(
            location,
            SoundSource.MUSIC,
            1,
            1,
            SoundInstance.createUnseededRandom(),
            false,
            0,
            SoundInstance.Attenuation.NONE,
            0,
            0,
            0,
            true);
    }
}
