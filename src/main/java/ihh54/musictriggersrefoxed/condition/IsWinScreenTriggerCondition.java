package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.resources.Identifier;

public record IsWinScreenTriggerCondition() implements TriggerCondition {
    public static final IsWinScreenTriggerCondition INSTANCE = new IsWinScreenTriggerCondition();
    public static final Identifier ID = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "is_win_screen");
    public static final MapCodec<IsWinScreenTriggerCondition> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return Minecraft.getInstance().screen instanceof WinScreen;
    }
}
