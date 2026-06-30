package ihh54.musictriggersrefoxed.mixin;

import ihh54.musictriggersrefoxed.MtrMusicManager;
import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MusicManager.class)
public class MusicManagerMixin {
    @Inject(method = "getCurrentMusicTranslationKey", at = @At("HEAD"), cancellable = true)
    private void injectGetCurrentMusicTranslationKey(CallbackInfoReturnable<String> cir) {
        String s = MtrMusicManager.INSTANCE.getCurrentMusicTranslationKey();
        if (s != null) {
            cir.setReturnValue(s);
        }
    }
}
