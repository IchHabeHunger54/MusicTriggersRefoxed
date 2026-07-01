package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.resources.Identifier;

public record NotTriggerCondition(TriggerCondition condition) implements TriggerCondition {
    public static final Identifier ID = MusicTriggersRefoxed.id("not");
    public static final MapCodec<NotTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.fieldOf("condition").forGetter(NotTriggerCondition::condition)
    ).apply(inst, NotTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return !condition.test();
    }
}
