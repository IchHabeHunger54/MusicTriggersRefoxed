package ihh54.responsivemusic.api.conditions;

import com.mojang.serialization.MapCodec;
import ihh54.responsivemusic.api.ResponsiveMusic;
import ihh54.responsivemusic.api.TriggerCondition;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

/// Trigger condition that checks whether the player is underwater. Do not instantiate, use [UnderwaterTriggerCondition#INSTANCE] instead.
public record UnderwaterTriggerCondition() implements TriggerCondition {
    public static final UnderwaterTriggerCondition INSTANCE = new UnderwaterTriggerCondition();
    public static final Identifier ID = ResponsiveMusic.id("underwater");
    public static final MapCodec<UnderwaterTriggerCondition> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        Player player = Minecraft.getInstance().player;
        return player != null && player.isUnderWater();
    }
}
