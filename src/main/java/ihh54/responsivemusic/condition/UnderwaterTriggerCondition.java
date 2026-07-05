package ihh54.responsivemusic.condition;

import com.mojang.serialization.MapCodec;
import ihh54.responsivemusic.ResponsiveMusic;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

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
