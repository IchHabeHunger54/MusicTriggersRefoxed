package ihh54.responsivemusic.api;

import com.google.gson.JsonElement;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.conditions.ConditionalOps;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/// [DataProvider] implementation for [MusicTrigger]s.
public abstract class MusicTriggerProvider implements DataProvider {
    private static final String EXCEPTION_MESSAGE = "Failed to encode %s: %s";
    private final PackOutput.PathProvider pathProvider;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;
    private final String modId;
    private final List<MusicTriggerBuilder> builders = new ArrayList<>();

    /// @param output         The [PackOutput] to use. Get this from the [GatherDataEvent].
    /// @param lookupProvider The [CompletableFuture<HolderLookup.Provider>] to use. Get this from the [GatherDataEvent].
    /// @param modId          The mod id to generate for.
    public MusicTriggerProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, ResponsiveMusic.MOD_ID + "/music_triggers");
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
                    .supplyAsync(() -> MusicTrigger.CODEC.encodeStart(ops, builder.build()).getOrThrow(message -> new RuntimeException(EXCEPTION_MESSAGE.formatted(path, message))).getAsJsonObject())
                    .thenComposeAsync(json -> DataProvider.saveStable(output, json, path));
            }).toArray(CompletableFuture[]::new));
        });
    }

    @Override
    public String getName() {
        return "Particle Spawners: " + modId;
    }

    /// Override this method to generate your entries.
    ///
    /// @param provider The [HolderLookup.Provider] to use.
    public abstract void generate(HolderLookup.Provider provider);

    /// Creates and adds a new [MusicTriggerBuilder].
    ///
    /// @param name     The name of the file being generated. Automatically prefixed with the provider's mod id.
    /// @param location The [Identifier] of the associated sound.
    public MusicTriggerBuilder builder(String name, Identifier location) {
        MusicTriggerBuilder builder = new MusicTriggerBuilder(Identifier.fromNamespaceAndPath(modId, name), location);
        builders.add(builder);
        return builder;
    }
}
