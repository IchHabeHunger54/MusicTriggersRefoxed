package ihh54.musictriggersrefoxed.mixin;

import ihh54.musictriggersrefoxed.MtrMusicManager;
import net.minecraft.client.sounds.MusicManager;
import net.minecraft.sounds.Music;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MusicManager.class)
public class MusicManagerMixin {
    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void injectTick(CallbackInfo ci) {
        if (MtrMusicManager.INSTANCE.tick()) {
            ci.cancel();
        }
    }

    @Inject(method = "startPlaying", at = @At("HEAD"))
    private void injectStartPlaying(Music music, CallbackInfo ci) {
        MtrMusicManager.INSTANCE.stopPlaying();
    }

    @Inject(method = "showNowPlayingToastIfNeeded", at = @At("HEAD"), cancellable = true)
    private void injectShowNowPlayingToastIfNeeded(CallbackInfo ci) {
        if (MtrMusicManager.INSTANCE.showNowPlayingToastIfNeeded()) {
            ci.cancel();
        }
    }

    @Inject(method = "stopPlaying()V", at = @At("HEAD"))
    private void injectStopPlaying(CallbackInfo ci) {
        MtrMusicManager.INSTANCE.stopPlaying();
    }

    @Inject(method = "isPlayingMusic", at = @At("HEAD"), cancellable = true)
    private void isPlayingMusic(Music music, CallbackInfoReturnable<Boolean> cir) {
        if (MtrMusicManager.INSTANCE.isPlayingMusic(music)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "getCurrentMusicTranslationKey", at = @At("HEAD"), cancellable = true)
    private void injectGetCurrentMusicTranslationKey(CallbackInfoReturnable<String> cir) {
        String s = MtrMusicManager.INSTANCE.getCurrentMusicTranslationKey();
        if (s != null) {
            cir.setReturnValue(s);
        }
    }

    @Inject(method = "setMinutesBetweenSongs", at = @At("HEAD"))
    private void injectSetMinutesBetweenSongs(MusicManager.MusicFrequency musicFrequency, CallbackInfo ci) {
        MtrMusicManager.INSTANCE.setMinutesBetweenSongs(musicFrequency);
    }
}
