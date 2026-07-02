package ihh54.musictriggersrefoxed.data;

import ihh54.musictriggersrefoxed.MusicTriggersRefoxed;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class MtrLanguageProvider extends LanguageProvider {
    public MtrLanguageProvider(PackOutput output) {
        super(output, MusicTriggersRefoxed.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("config." + MusicTriggersRefoxed.MOD_ID + ".play_continuously", "Play Continuously");
        add("config." + MusicTriggersRefoxed.MOD_ID + ".play_continuously.tooltip", "Whether music will always be played, ignoring vanilla's timing. If false, will play music only when vanilla would also play music.");
        add("config." + MusicTriggersRefoxed.MOD_ID + ".ignore_empty_music", "Ignore Empty Music");
        add("config." + MusicTriggersRefoxed.MOD_ID + ".ignore_empty_music.tooltip", "Whether music will always be played, even if vanilla explicitly disables it (e.g. in Pale Forests).");
        add("config." + MusicTriggersRefoxed.MOD_ID + ".extra_logging", "Extra Logging");
        add("config." + MusicTriggersRefoxed.MOD_ID + ".extra_logging.tooltip", "Whether additional information will be logged. Set this to true if you are developing a music pack.");
    }
}
