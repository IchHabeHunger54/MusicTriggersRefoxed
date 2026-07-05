package ihh54.responsivemusic.api;

import com.mojang.serialization.MapCodec;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.InitializeClientRegistriesEvent;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

/// Holds all [TriggerCondition]s.
public final class TriggerConditionRegistry {
    private static final Map<Identifier, TriggerCondition.Type> TRIGGER_CONDITIONS = new HashMap<>();

    private TriggerConditionRegistry() {}

    /// Register a new [TriggerCondition]. Call this from [InitializeClientRegistriesEvent].
    ///
    /// @param id    The [Identifier] of the [TriggerCondition].
    /// @param codec The [MapCodec] of the [TriggerCondition].
    public static synchronized void register(Identifier id, MapCodec<? extends TriggerCondition> codec) {
        TRIGGER_CONDITIONS.put(id, new TriggerCondition.Type(id, codec));
    }

    /// @return The [TriggerCondition] with the given [Identifier], or `null` if no such [TriggerCondition] was found.
    public static TriggerCondition.@Nullable Type get(Identifier id) {
        return TRIGGER_CONDITIONS.get(id);
    }
}
