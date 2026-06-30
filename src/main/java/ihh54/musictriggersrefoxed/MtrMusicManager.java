package ihh54.musictriggersrefoxed;

import ihh54.musictriggersrefoxed.resource.MusicTrigger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.MusicManager;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

public final class MtrMusicManager {
    public static final MtrMusicManager INSTANCE = new MtrMusicManager();
    private static final int STARTING_DELAY = 100;
    private final RandomSource random = RandomSource.create();
    @Nullable
    private SoundInstance currentMusic;
    private MusicManager.MusicFrequency gameMusicFrequency;
    private float currentGain = 1.0F;
    private int nextSongDelay = STARTING_DELAY;
    private boolean toastShown = false;

    private MtrMusicManager() {
        gameMusicFrequency = Minecraft.getInstance().options.musicFrequency().get();
    }

    public boolean tick() {
        Minecraft mc = Minecraft.getInstance();
        float volume = mc.getMusicVolume();
        if (currentMusic != null && currentGain != volume && !fadePlaying(volume)) return true;
        MusicTrigger music = getSituationalMusic();
        if (music == null) {
            if (currentMusic != null) {
                stopPlaying();
            }
            nextSongDelay = 0;
            return false;
        }
        if (currentMusic != null) {
            if (!music.location().equals(currentMusic.getIdentifier())) {
                mc.getSoundManager().stop(currentMusic);
                nextSongDelay = Mth.nextInt(random, 0, music.minDelay() / 2);
            }
            if (!mc.getSoundManager().isActive(currentMusic)) {
                currentMusic = null;
                nextSongDelay = Math.min(nextSongDelay, getNextSongDelay(music, random));
            }
        }
        nextSongDelay = Math.min(nextSongDelay, getNextSongDelay(music, random));
        if (currentMusic == null && nextSongDelay-- <= 0) {
            currentMusic = music.createSoundInstance();
            switch (Minecraft.getInstance().getSoundManager().play(currentMusic)) {
                case STARTED:
                    Minecraft.getInstance().getToastManager().showNowPlayingToast();
                    toastShown = true;
                    break;
                case STARTED_SILENTLY:
                    toastShown = false;
            }
            nextSongDelay = Integer.MAX_VALUE;
        }
        return true;
    }

    public boolean showNowPlayingToastIfNeeded() {
        if (toastShown) return false;
        Minecraft.getInstance().getToastManager().showNowPlayingToast();
        toastShown = true;
        return true;
    }

    public void stopPlaying() {
        if (currentMusic != null) {
            Minecraft.getInstance().getSoundManager().stop(currentMusic);
            currentMusic = null;
            Minecraft.getInstance().getToastManager().hideNowPlayingToast();
        }
        nextSongDelay += STARTING_DELAY;
    }

    public boolean isPlayingMusic(Music music) {
        return currentMusic != null && music.sound().value().location().equals(currentMusic.getIdentifier());
    }

    @Nullable
    public String getCurrentMusicTranslationKey() {
        if (currentMusic != null) {
            Sound sound = currentMusic.getSound();
            if (sound != null) return sound.getLocation().toShortLanguageKey();
        }
        return null;
    }

    public void setMinutesBetweenSongs(MusicManager.MusicFrequency musicFrequency) {
        gameMusicFrequency = musicFrequency;
        nextSongDelay = getNextSongDelay(getSituationalMusic(), random);
    }

    @Nullable
    private MusicTrigger getSituationalMusic() {
        return MusicTrigger.OVERWORLD_DAY;
    }

    private boolean fadePlaying(float volume) {
        if (currentMusic == null) return false;
        if (currentGain == volume) return true;
        if (currentGain < volume) {
            currentGain = currentGain + Mth.clamp(currentGain, 5.0E-4F, 0.005F);
            if (currentGain > volume) {
                currentGain = volume;
            }
        } else {
            currentGain = 0.03F * volume + 0.97F * currentGain;
            if (Math.abs(currentGain - volume) < 1.0E-4F || currentGain < volume) {
                currentGain = volume;
            }
        }
        currentGain = Mth.clamp(currentGain, 0.0F, 1.0F);
        if (currentGain <= 1.0E-4F) {
            stopPlaying();
            return false;
        } else {
            Minecraft.getInstance().getSoundManager().updateCategoryVolume(SoundSource.MUSIC, currentGain);
            return true;
        }
    }

    private int getNextSongDelay(@Nullable MusicTrigger music, RandomSource random) {
        if (gameMusicFrequency == MusicManager.MusicFrequency.CONSTANT) return music == null ? 0 : STARTING_DELAY;
        int maxFrequency = switch (gameMusicFrequency) {
            case DEFAULT -> 24000;
            case FREQUENT -> 12000;
            default -> 0;
        };
        return music == null ? maxFrequency : Mth.nextInt(random, Math.min(music.minDelay(), maxFrequency), Math.min(music.maxDelay(), maxFrequency));
    }
}
