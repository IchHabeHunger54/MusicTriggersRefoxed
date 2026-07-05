package ihh54.responsivemusic;

import ihh54.responsivemusic.api.MusicSoundInstance;
import ihh54.responsivemusic.api.MusicTrigger;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.RmMetadataSection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.server.packs.PackResources;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import org.jspecify.annotations.Nullable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class RmMusicManager {
    public static final RmMusicManager INSTANCE = new RmMusicManager();
    private final RandomSource random = RandomSource.create();
    private final List<MusicSoundInstance> fadeOuts = new ArrayList<>();
    @Nullable
    private MusicTrigger currentTrigger;
    @Nullable
    private MusicSoundInstance currentSound;

    private RmMusicManager() {}

    public void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (RmConfig.PLAY_CONTINUOUSLY.get() || mc.getResourceManager().listPacks().anyMatch(RmMusicManager::readMetadata)) {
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
        if (music == null && !RmConfig.IGNORE_EMPTY_MUSIC.get()) {
            if (RmConfig.EXTRA_LOGGING.get()) {
                ResponsiveMusic.LOGGER.debug("Canceling playing of music because music selected by Minecraft was empty");
            }
            if (currentSound != null) {
                fadeOuts.add(currentSound);
            }
            currentTrigger = null;
            currentSound = null;
            event.setSound(null);
            return;
        }
        MusicTrigger trigger = MusicTriggerManager.INSTANCE.getSituationalMusic();
        if (currentTrigger != null && trigger != null && currentTrigger.locations().equals(trigger.locations())) {
            if (RmConfig.EXTRA_LOGGING.get()) {
                ResponsiveMusic.LOGGER.debug("Continuing music {}", currentSound.getIdentifier());
            }
            event.setSound(null);
            return;
        }
        if (currentSound != null) {
            if (RmConfig.EXTRA_LOGGING.get()) {
                ResponsiveMusic.LOGGER.debug("Stopping music {}", currentSound.getIdentifier());
            }
            fadeOuts.add(currentSound);
            currentTrigger = null;
            currentSound = null;
            event.setSound(null);
        }
        if (trigger != null) {
            currentTrigger = trigger;
            currentSound = trigger.createSoundInstance(random);
            if (RmConfig.EXTRA_LOGGING.get()) {
                ResponsiveMusic.LOGGER.debug("Starting music {}", currentSound.getIdentifier());
            }
            event.setSound(currentSound);
        } else {
            currentTrigger = null;
            currentSound = null;
        }
    }

    private static boolean readMetadata(PackResources resources) {
        try {
            RmMetadataSection metadataSection = resources.getMetadataSection(RmMetadataSection.TYPE);
            return metadataSection != null && metadataSection.playContinuously();
        } catch (IOException e) {
            return false;
        }
    }
}
