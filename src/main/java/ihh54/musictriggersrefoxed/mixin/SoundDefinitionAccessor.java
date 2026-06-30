package ihh54.musictriggersrefoxed.mixin;

import com.google.gson.JsonObject;
import net.neoforged.neoforge.common.data.SoundDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(SoundDefinition.class)
public interface SoundDefinitionAccessor {
    @Invoker
    JsonObject callSerialize();
}
