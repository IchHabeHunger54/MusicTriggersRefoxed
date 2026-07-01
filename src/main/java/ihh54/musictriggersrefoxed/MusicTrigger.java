package ihh54.musictriggersrefoxed;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.condition.TriggerCondition;
import net.minecraft.resources.Identifier;

import java.util.List;

public record MusicTrigger(Identifier location, float priority, List<TriggerCondition> playingConditions) {
    public static final Codec<MusicTrigger> CODEC = RecordCodecBuilder.create(inst -> inst.group(
        Identifier.CODEC.fieldOf("location").forGetter(MusicTrigger::location),
        Codec.FLOAT.optionalFieldOf("priority", 0f).forGetter(MusicTrigger::priority),
        TriggerCondition.CODEC.listOf().optionalFieldOf("playing_conditions", List.of()).forGetter(MusicTrigger::playingConditions)
    ).apply(inst, MusicTrigger::new));

    public boolean test() {
        return playingConditions
            .stream()
            .allMatch(TriggerCondition::test);
    }

    public MusicSoundInstance createSoundInstance() {
        return new MusicSoundInstance(location, 1, 1, 0.01f);
    }
}
