package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTrigger;
import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import ihh54.musictriggersrefoxed.condition.IsMainMenuTriggerCondition;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class MtrMusicTriggerProvider extends MusicTriggerProvider {
    public MtrMusicTriggerProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MusicTriggersRefoxed.MOD_ID);
    }

    @Override
    public void generate(HolderLookup.Provider provider) {
        builder("overworld_day", new MusicTrigger(Identifier.fromNamespaceAndPath(MusicTriggersRefoxed.MOD_ID, "terraria.overworld_day"), Optional.empty(), 0, 0, 0, List.of(IsMainMenuTriggerCondition.INSTANCE)));
    }
}
