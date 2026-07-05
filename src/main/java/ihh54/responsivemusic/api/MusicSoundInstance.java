package ihh54.responsivemusic.api;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;

/// Extension of [SimpleSoundInstance] that allows for mod-specific settings as needed.
public class MusicSoundInstance extends SimpleSoundInstance {
    /// The fade-out speed.
    protected float fadeOut;

    /// @param location The [Identifier] of the sound to use.
    /// @param volume   The volume to use.
    /// @param pitch    The pitch to use.
    /// @param fadeOut  The fade-out speed to use.
    public MusicSoundInstance(Identifier location, float volume, float pitch, float fadeOut) {
        super(location, SoundSource.MUSIC, volume, pitch, SoundInstance.createUnseededRandom(), true, 0, Attenuation.NONE, 0, 0, 0, true);
        this.fadeOut = fadeOut;
    }

    public void tickFadeOut() {
        volume -= fadeOut;
    }
}
