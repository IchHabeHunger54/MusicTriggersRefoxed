package ihh54.musictriggersrefoxed.resource;

import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

import java.util.List;
import java.util.Optional;

public record MusicTrigger(Identifier location, Optional<Component> displayName, float priority, int minDelay, int maxDelay, List<TriggerCondition> playingConditions) {
    public static final Identifier OVERWORLD_DAY_IDENTIFIER = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MODID, "musictriggersrefoxed.terraria.overworld_day");
    public static final MusicTrigger OVERWORLD_DAY = new MusicTrigger(OVERWORLD_DAY_IDENTIFIER, Optional.empty(), 0, 0, 0, List.of());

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
