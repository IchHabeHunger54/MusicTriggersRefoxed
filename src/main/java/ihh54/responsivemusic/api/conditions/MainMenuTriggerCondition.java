package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/// Trigger condition that checks whether the player is in the main menu. Do not instantiate, use [MainMenuTriggerCondition#INSTANCE] instead.
public record MainMenuTriggerCondition() implements TriggerCondition {
    public static final MainMenuTriggerCondition INSTANCE = new MainMenuTriggerCondition();
    public static final Identifier ID = ResponsiveMusic.id("main_menu");
    public static final MapCodec<MainMenuTriggerCondition> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return Minecraft.getInstance().player == null;
    }
}
