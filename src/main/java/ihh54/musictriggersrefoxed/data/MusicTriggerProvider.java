package ihh54.musictriggersrefoxed.data;

import com.mojang.serialization.JsonOps;
import ihh54.musictriggersrefoxed.MusicTrigger;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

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
    private final String modId;
    private final List<MusicTriggerBuilder> builders = new ArrayList<>();

    public MusicTriggerProvider(PackOutput output, String modId) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, MusicTriggersRefoxed.MOD_ID + "/music_triggers");
        this.modId = modId;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        generate();
        Set<Identifier> ids = Collections.synchronizedSet(new HashSet<>());
        return CompletableFuture.allOf(builders.stream().map(builder -> {
            if (!ids.add(builder.id)) throw new IllegalStateException("Duplicate datagenned object " + builder.id);
            Path path = pathProvider.json(builder.id);
            return CompletableFuture
                .supplyAsync(() -> MusicTrigger.CODEC.encodeStart(JsonOps.INSTANCE, builder.build()).getOrThrow(message -> new RuntimeException(EXCEPTION_MESSAGE.formatted(path, message))).getAsJsonObject())
                .thenComposeAsync(json -> DataProvider.saveStable(output, json, path));
        }).toArray(CompletableFuture[]::new));
    }

    @Override
    public String getName() {
        return "Particle Spawners: " + modId;
    }

    public abstract void generate();

    public MusicTriggerBuilder builder(String name, Identifier location) {
        MusicTriggerBuilder builder = new MusicTriggerBuilder(Identifier.fromNamespaceAndPath(modId, name), location);
        builders.add(builder);
        return builder;
    }
}
