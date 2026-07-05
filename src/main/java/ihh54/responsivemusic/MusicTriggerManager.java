package ihh54.responsivemusic;

import ihh54.responsivemusic.api.MusicTrigger;
import ihh54.responsivemusic.api.ResponsiveMusic;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public final class MusicTriggerManager extends SimpleJsonResourceReloadListener<MusicTrigger> {
    public static final Identifier ID = ResponsiveMusic.id("music_triggers");
    public static final MusicTriggerManager INSTANCE = new MusicTriggerManager();
    private final List<MusicTrigger> triggers = new ArrayList<>();

    private MusicTriggerManager() {
        super(MusicTrigger.CODEC, FileToIdConverter.registry(ResourceKey.createRegistryKey(ID)));
    }

    @Override
    protected void apply(Map<Identifier, MusicTrigger> preparations, ResourceManager manager, ProfilerFiller profiler) {
        triggers.clear();
        triggers.addAll(preparations.values());
        triggers.sort(Comparator.comparing(MusicTrigger::priority).reversed());
    }

    @Nullable
    public MusicTrigger getSituationalMusic() {
        return triggers.stream()
            .filter(MusicTrigger::test)
            .findFirst()
            .orElse(null);
    }
}
