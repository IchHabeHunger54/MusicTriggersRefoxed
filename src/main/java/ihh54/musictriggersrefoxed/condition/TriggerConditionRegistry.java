package ihh54.musictriggersrefoxed.condition;

import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public class TriggerConditionRegistry {
    private static final Map<Identifier, TriggerCondition.Type> TRIGGER_CONDITIONS = new HashMap<>();

    public static synchronized void register(Identifier id, MapCodec<? extends TriggerCondition> codec) {
        TRIGGER_CONDITIONS.put(id, new TriggerCondition.Type(id, codec));
    }

    public static TriggerCondition.@Nullable Type get(Identifier id) {
        return TRIGGER_CONDITIONS.get(id);
    }
}
