package ihh54.musictriggersrefoxed;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundSource;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class MtrMusicManager {
    public static final MtrMusicManager INSTANCE = new MtrMusicManager();
    private final List<MusicSoundInstance> fadeOuts = new ArrayList<>();
    @Nullable
    private MusicTrigger currentTrigger;
    @Nullable
    private MusicSoundInstance currentSound;
    @Nullable
    private Identifier replaced;

    private MtrMusicManager() {}

    public void tick() {
        if (fadeOuts.isEmpty()) return;
        for (MusicSoundInstance sound : fadeOuts) {
            sound.tickFadeOut();
            if (sound.getVolume() <= 0) {
                Minecraft.getInstance().getSoundManager().stop(sound);
            }
        }
        fadeOuts.removeIf(sound -> sound.getVolume() <= 0);
        Minecraft.getInstance().getSoundManager().refreshCategoryVolume(SoundSource.MASTER);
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
        //TODO 26.2+ reevaluate
        Music music = ClientHooks.selectMusic(mc.getSituationalMusic(), currentSound);
        if (music == null) {
            MusicTriggersRefoxed.LOGGER.debug("Canceling playing of music because music selected by Minecraft was empty");
            event.setSound(null);
            return;
        }
        Identifier selected = music.sound().getKey().identifier();
        if (!sound.getIdentifier().equals(selected)) return;
        if (selected.equals(replaced)) {
            MusicTriggersRefoxed.LOGGER.debug("Canceling playing of music {} as it has already been replaced", replaced);
            event.setSound(null);
            return;
        }
        MusicTrigger trigger = MusicTriggerManager.INSTANCE.getSituationalMusic();
        if (currentTrigger != null && trigger != null && currentTrigger.location().equals(trigger.location())) {
            MusicTriggersRefoxed.LOGGER.debug("Continuing to play music {} as replaced music changes from {} to {}", currentSound.getIdentifier(), replaced, selected);
            replaced = selected;
            event.setSound(null);
            return;
        }
        if (currentSound != null) {
            MusicTriggersRefoxed.LOGGER.debug("Stopping music {}", currentSound.getIdentifier());
            fadeOuts.add(currentSound);
            currentSound = null;
            event.setSound(null);
        }
        if (trigger != null) {
            currentTrigger = trigger;
            currentSound = trigger.createSoundInstance();
            replaced = selected;
            MusicTriggersRefoxed.LOGGER.debug("Replacing music {} with music {}", replaced, currentSound.getIdentifier());
            event.setSound(currentSound);
        } else {
            currentTrigger = null;
            currentSound = null;
            replaced = null;
        }
    }
}
