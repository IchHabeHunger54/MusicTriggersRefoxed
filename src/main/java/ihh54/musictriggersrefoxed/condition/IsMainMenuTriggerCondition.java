package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public record IsMainMenuTriggerCondition() implements TriggerCondition {
    public static final IsMainMenuTriggerCondition INSTANCE = new IsMainMenuTriggerCondition();
    public static final Identifier ID = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "is_main_menu");
    public static final MapCodec<IsMainMenuTriggerCondition> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return Minecraft.getInstance().player == null;
    }
}
