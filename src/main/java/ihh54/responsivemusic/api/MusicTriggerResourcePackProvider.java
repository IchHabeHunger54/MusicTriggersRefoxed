package ihh54.responsivemusic.api;

import com.google.gson.JsonObject;
import ihh54.responsivemusic.mixin.SoundDefinitionAccessor;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.util.InclusiveRange;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.common.data.SoundDefinition;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.UnaryOperator;

/// Helper class for generating full resource packs for the mod.
public abstract class MusicTriggerResourcePackProvider implements DataProvider {
    private final PackOutput output;
    private final CompletableFuture<HolderLookup.Provider> lookupProvider;
    private final String modId;
    private final String description;
    private final boolean playContinuously;
    private final PackMetadataGenerator packMetadataProvider;
    private final LanguageProvider languageProvider;
    private final MusicTriggerProvider musicTriggerProvider;
    private final SoundsJsonProvider soundDefinitionsProvider;

    /// @param event            The [GatherDataEvent] used to generate data.
    /// @param modId            The id of the mod/resource pack.
    /// @param description      The description of the resource pack.
    /// @param playContinuously Whether music will be played continuously when the mod/resource pack is loaded.
    public MusicTriggerResourcePackProvider(GatherDataEvent event, String modId, String description, boolean playContinuously) {
        this.output = event.getGenerator().getPackOutput();
        this.lookupProvider = event.getLookupProvider();
        this.modId = modId;
        this.description = description;
        this.playContinuously = playContinuously;
        packMetadataProvider = new PackMetadataGenerator(output);
        languageProvider = new LanguageProvider(output, modId, "en_us") {
            @Override
            protected void addTranslations() {}
        };
        musicTriggerProvider = new MusicTriggerProvider(output, event.getLookupProvider(), modId) {
            @Override
            public void generate(HolderLookup.Provider registries) {}
        };
        soundDefinitionsProvider = new SoundsJsonProvider(output, modId);
        event.addProvider(this);
    }

    @Override
    public CompletableFuture<?> run(CachedOutput cache) {
        return lookupProvider.thenCompose(provider -> {
            packMetadataProvider.add(PackMetadataSection.CLIENT_TYPE, new PackMetadataSection(Component.literal(description), new InclusiveRange<>(PackFormat.of(15, 0), PackFormat.of(Integer.MAX_VALUE, Integer.MAX_VALUE))));
            packMetadataProvider.add(RmMetadataSection.TYPE, new RmMetadataSection(playContinuously));
            generate(provider);
            return CompletableFuture.allOf(packMetadataProvider.run(cache), languageProvider.run(cache), musicTriggerProvider.run(cache), soundDefinitionsProvider.run(cache));
        });
    }

    @Override
    public String getName() {
        return "Music Trigger Resource Packs for mod: " + modId;
    }

    /// Override this method to generate your entries.
    ///
    /// @param provider The [HolderLookup.Provider] to use.
    protected abstract void generate(HolderLookup.Provider provider);

    /// Adds a music trigger, its associated sound and a translation. Assumes the sound to be at `assets/<mod_id>/sounds/<name>`.
    ///
    /// @param name                    The name of the sound, relative to `assets/<mod_id>/sounds`. Also used as the filename of the trigger.
    /// @param displayName             The display name of the sound, shown in the in-game music toast if it is enabled.
    /// @param soundDefinitionOperator A [UnaryOperator] to perform additional operations on the [SoundDefinition].
    /// @param soundOperator           A [UnaryOperator] to perform additional operations on the [SoundDefinition.Sound].
    /// @param musicTriggerOperator    A [UnaryOperator] to perform additional operations on the [MusicTriggerBuilder].
    public void add(String name, String displayName, UnaryOperator<SoundDefinition> soundDefinitionOperator, UnaryOperator<SoundDefinition.Sound> soundOperator, UnaryOperator<MusicTriggerBuilder> musicTriggerOperator) {
        Identifier location = Identifier.fromNamespaceAndPath(modId, name);
        Identifier prefixedLocation = location.withPrefix("music.");
        languageProvider.add(prefixedLocation.toShortLanguageKey(), displayName);
        soundDefinitionsProvider.add(prefixedLocation, soundDefinitionOperator.apply(SoundDefinition.definition()
            .with(soundOperator.apply(SoundDefinition.Sound.sound(location, SoundDefinition.SoundType.SOUND)))));
        musicTriggerOperator.apply(musicTriggerProvider.builder(name, prefixedLocation));
    }

    /// Adds a music trigger, its associated sounds and translations. Assumes the sounds to be at `assets/<mod_id>/sounds/<name>`.
    ///
    /// @param soundsAndDisplayNames   A list of strings, representing pairs of sounds and their display names. Must be non-empty and of even length. The first entry will be used as the filename of the trigger.
    /// @param soundDefinitionOperator A [UnaryOperator] to perform additional operations on the [SoundDefinition].
    /// @param soundOperator           A [UnaryOperator] to perform additional operations on the [SoundDefinition.Sound].
    /// @param musicTriggerOperator    A [UnaryOperator] to perform additional operations on the [MusicTriggerBuilder].
    public void add(List<String> soundsAndDisplayNames, UnaryOperator<SoundDefinition> soundDefinitionOperator, UnaryOperator<SoundDefinition.Sound> soundOperator, UnaryOperator<MusicTriggerBuilder> musicTriggerOperator) {
        if (soundsAndDisplayNames.isEmpty()) throw new IllegalArgumentException("soundsAndDisplayNames must not be empty");
        if (soundsAndDisplayNames.size() % 2 != 0) throw new IllegalArgumentException("soundsAndDisplayNames must be of even size");
        MusicTriggerBuilder builder = null;
        for (int i = 0; i < soundsAndDisplayNames.size(); i += 2) {
            Identifier location = Identifier.fromNamespaceAndPath(modId, soundsAndDisplayNames.get(i));
            Identifier prefixedLocation = location.withPrefix("music.");
            languageProvider.add(prefixedLocation.toShortLanguageKey(), soundsAndDisplayNames.get(i + 1));
            soundDefinitionsProvider.add(prefixedLocation, soundDefinitionOperator.apply(SoundDefinition.definition()
                .with(soundOperator.apply(SoundDefinition.Sound.sound(location, SoundDefinition.SoundType.SOUND)))));
            builder = i == 0
                ? musicTriggerProvider.builder(soundsAndDisplayNames.getFirst(), prefixedLocation)
                : builder.location(prefixedLocation);
        }
        musicTriggerOperator.apply(builder);
    }

    /// [SoundDefinitionsProvider] extension needed to avoid self-clearing of the provider.
    private class SoundsJsonProvider extends SoundDefinitionsProvider {
        private final Map<String, SoundDefinition> sounds = new LinkedHashMap<>();

        private SoundsJsonProvider(PackOutput output, String modId) {
            super(output, modId);
        }

        @Override
        public void registerSounds() {
        }

        @Override
        public void add(Identifier soundEvent, SoundDefinition definition) {
            if (this.sounds.put(soundEvent.getPath(), definition) != null) {
                throw new IllegalStateException("Sound event '" + modId + ":" + soundEvent + "' already exists");
            }
        }

        @Override
        public CompletableFuture<?> run(CachedOutput cache) {
            return sounds.isEmpty()
                ? CompletableFuture.allOf()
                : DataProvider.saveStable(cache, mapToJson(sounds), output.getOutputFolder(PackOutput.Target.RESOURCE_PACK).resolve(modId).resolve("sounds.json"));
        }

        @SuppressWarnings("DataFlowIssue")
        private JsonObject mapToJson(final Map<String, SoundDefinition> map) {
            final JsonObject obj = new JsonObject();
            map.forEach((k, v) -> obj.add(k, ((SoundDefinitionAccessor) (Object) v).callSerialize()));
            return obj;
        }
    }
}
