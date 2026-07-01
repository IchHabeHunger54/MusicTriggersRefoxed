package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public record UnderwaterTriggerCondition() implements TriggerCondition {
    public static final UnderwaterTriggerCondition INSTANCE = new UnderwaterTriggerCondition();
    public static final Identifier ID = MusicTriggersRefoxed.id("underwater");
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
