package ihh54.musictriggersrefoxed;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.Music;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import org.jspecify.annotations.Nullable;

public final class MtrMusicManager {
    public static final MtrMusicManager INSTANCE = new MtrMusicManager();
    @Nullable
    private SoundInstance currentMusic;
    @Nullable
    private Identifier replaced;

    private MtrMusicManager() {}

    @Nullable
    public String getCurrentMusicTranslationKey() {
        if (currentMusic != null) {
            Sound sound = currentMusic.getSound();
            if (sound != null) return sound.getLocation().withPrefix("music.").toShortLanguageKey();
        }
        return null;
    }

    public void onPlaySound(PlaySoundEvent event) {
        Minecraft mc = Minecraft.getInstance();
        SoundInstance sound = event.getSound();
        Music music = ClientHooks.selectMusic(mc.getSituationalMusic(), currentMusic);
        if (music == null) {
            event.setSound(null);
            return;
        }
        Identifier selected = music.sound().getKey().identifier();
        if (sound == null || !sound.getIdentifier().equals(selected)) return;
        //TODO 26.2+ reevaluate
        if (selected.equals(replaced)) {
            event.setSound(null);
            return;
        }
        MusicTrigger trigger = MusicTriggerManager.INSTANCE.getSituationalMusic();
        if (trigger != null) {
            currentMusic = trigger.createSoundInstance();
            replaced = selected;
            event.setSound(currentMusic);
        } else {
            currentMusic = null;
            replaced = null;
        }
    }
}
