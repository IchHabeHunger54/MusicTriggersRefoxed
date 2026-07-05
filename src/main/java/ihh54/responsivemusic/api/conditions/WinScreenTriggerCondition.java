package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.WinScreen;
import net.minecraft.resources.Identifier;

/// Trigger condition that checks whether the player is in the win/end poem screen. Do not instantiate, use [WinScreenTriggerCondition#INSTANCE] instead.
public record WinScreenTriggerCondition() implements TriggerCondition {
    public static final WinScreenTriggerCondition INSTANCE = new WinScreenTriggerCondition();
    public static final Identifier ID = ResponsiveMusic.id("win_screen");
    public static final MapCodec<WinScreenTriggerCondition> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return Minecraft.getInstance().screen instanceof WinScreen;
    }
}
