package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.resources.Identifier;

import java.util.Arrays;
import java.util.List;

public record OrTriggerCondition(List<TriggerCondition> conditions) implements TriggerCondition {
    public static final Identifier ID = MusicTriggersRefoxed.id("or");
    public static final MapCodec<OrTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.listOf().fieldOf("conditions").forGetter(OrTriggerCondition::conditions)
    ).apply(inst, OrTriggerCondition::new));

    public OrTriggerCondition(TriggerCondition... conditions) {
        this(Arrays.asList(conditions));
    }

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return conditions.stream().anyMatch(TriggerCondition::test);
    }
}
