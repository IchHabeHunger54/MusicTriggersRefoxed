package ihh54.musictriggersrefoxed;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class MtrMusicManager {
    public static final MtrMusicManager INSTANCE = new MtrMusicManager();
    private final RandomSource random = RandomSource.create();
    private final List<MusicSoundInstance> fadeOuts = new ArrayList<>();
    @Nullable
    private MusicTrigger currentTrigger;
    @Nullable
    private MusicSoundInstance currentSound;

    private MtrMusicManager() {}

    public void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (MtrConfig.PLAY_CONTINUOUSLY.get()) {
            mc.getMusicManager().nextSongDelay = 0;
        }
        if (fadeOuts.isEmpty()) return;
        for (MusicSoundInstance sound : fadeOuts) {
            sound.tickFadeOut();
            if (sound.getVolume() <= 0) {
                mc.getSoundManager().stop(sound);
            }
        }
        fadeOuts.removeIf(sound -> sound.getVolume() <= 0);
        mc.getSoundManager().refreshCategoryVolume(SoundSource.MASTER);
    }

    @Nullable
    public String getCurrentMusicTranslationKey() {
        if (currentSound != null) {
            Sound sound = currentSound.getSound();
            if (sound != null) return sound.getLocation().withPrefix("music.").toShortLanguageKey();
        }
        return null;
    }

    @SuppressWarnings("DataFlowIssue")
    public void onPlaySound(PlaySoundEvent event) {
        Minecraft mc = Minecraft.getInstance();
        SoundInstance sound = event.getSound();
        if (sound == null) return;
        Music music = ClientHooks.selectMusic(mc.getSituationalMusic(), currentSound);
        if (music != null && !sound.getIdentifier().equals(music.sound().getKey().identifier())) return;
        if (music == null && !MtrConfig.IGNORE_EMPTY_MUSIC.get()) {
            if (MtrConfig.EXTRA_LOGGING.get()) {
                MusicTriggersRefoxed.LOGGER.debug("Canceling playing of music because music selected by Minecraft was empty");
            }
            fadeOuts.add(currentSound);
            currentTrigger = null;
            currentSound = null;
            event.setSound(null);
            return;
        }
        MusicTrigger trigger = MusicTriggerManager.INSTANCE.getSituationalMusic();
        if (currentTrigger != null && trigger != null && currentTrigger.locations().equals(trigger.locations())) {
            if (MtrConfig.EXTRA_LOGGING.get()) {
                MusicTriggersRefoxed.LOGGER.debug("Continuing music {}", currentSound.getIdentifier());
            }
            event.setSound(null);
            return;
        }
        if (currentSound != null) {
            if (MtrConfig.EXTRA_LOGGING.get()) {
                MusicTriggersRefoxed.LOGGER.debug("Stopping music {}", currentSound.getIdentifier());
            }
            fadeOuts.add(currentSound);
            currentTrigger = null;
            currentSound = null;
            event.setSound(null);
        }
        if (trigger != null) {
            currentTrigger = trigger;
            currentSound = trigger.createSoundInstance(random);
            if (MtrConfig.EXTRA_LOGGING.get()) {
                MusicTriggersRefoxed.LOGGER.debug("Starting music {}", currentSound.getIdentifier());
            }
            event.setSound(currentSound);
        } else {
            currentTrigger = null;
            currentSound = null;
        }
    }
}
