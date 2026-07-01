package ihh54.musictriggersrefoxed;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

public class MusicSoundInstance extends SimpleSoundInstance {
    protected float fadeOut;

    public MusicSoundInstance(Identifier location, float volume, float pitch, float fadeOut) {
        super(location, SoundSource.MUSIC, volume, pitch, SoundInstance.createUnseededRandom(), true, 0, Attenuation.NONE, 0, 0, 0, true);
        this.fadeOut = fadeOut;
    }

    public void tickFadeOut() {
        volume -= fadeOut;
    }
}
