package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.resources.Identifier;

import java.util.List;

public record AndTriggerCondition(List<TriggerCondition> conditions) implements TriggerCondition {
    public static final Identifier ID = Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "and");
    public static final MapCodec<AndTriggerCondition> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
        TriggerCondition.CODEC.listOf().fieldOf("conditions").forGetter(AndTriggerCondition::conditions)
    ).apply(inst, AndTriggerCondition::new));

    @Override
    public Identifier id() {
        return ID;
    }

    @Override
    public boolean test() {
        return conditions.stream().allMatch(TriggerCondition::test);
    }
}
