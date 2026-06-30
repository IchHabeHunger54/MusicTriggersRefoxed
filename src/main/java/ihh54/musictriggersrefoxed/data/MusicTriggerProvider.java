package ihh54.musictriggersrefoxed.data;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import ihh54.musictriggersrefoxed.MusicTrigger;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.conditions.ConditionalOps;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public abstract class MusicTriggerProvider implements DataProvider {
    private static final String EXCEPTION_MESSAGE = "Failed to encode %s: %s";
    private final PackOutput.PathProvider pathProvider;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;
    private final String modId;
    private final List<MusicTriggerBuilder> builders = new ArrayList<>();

    public MusicTriggerProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, MusicTriggersRefoxed.MOD_ID + "/music_triggers");
        this.lookupProvider = lookupProvider;
        this.modId = modId;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        return lookupProvider.thenCompose(provider -> {
            generate(provider);
            DynamicOps<JsonElement> ops = provider.createSerializationContext(ConditionalOps.create(JsonOps.INSTANCE, provider));
            Set<Identifier> ids = Collections.synchronizedSet(new HashSet<>());
            return CompletableFuture.allOf(builders.stream().map(builder -> {
                if (!ids.add(builder.id)) throw new IllegalStateException("Duplicate datagenned object " + builder.id);
                Path path = pathProvider.json(builder.id);
                return CompletableFuture
                    .supplyAsync(() -> {
                        JsonObject json = MusicTrigger.CODEC.encodeStart(ops, builder.build()).getOrThrow(message -> new RuntimeException(EXCEPTION_MESSAGE.formatted(path, message))).getAsJsonObject();
/*TODO
                        List<ICondition> conditions = builder.getConditions();
                        if (!conditions.isEmpty()) {
                            json.add(ConditionalOps.DEFAULT_CONDITIONS_KEY, ICondition.LIST_CODEC.encodeStart(ops, conditions).getOrThrow(message -> new RuntimeException(EXCEPTION_MESSAGE.formatted(path, message))));
                        }
*/
                        return json;
                    })
                    .thenComposeAsync(json -> DataProvider.saveStable(output, json, path));
            }).toArray(CompletableFuture[]::new));
        });
    }

    @Override
    public String getName() {
        return "Particle Spawners: " + modId;
    }

    public abstract void generate(HolderLookup.Provider provider);

    public MusicTriggerBuilder builder(String name, MusicTrigger trigger) {
        MusicTriggerBuilder builder = new MusicTriggerBuilder(Identifier.fromNamespaceAndPath(modId, name), trigger);
        builders.add(builder);
        return builder;
    }
}
