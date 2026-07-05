package ihh54.responsivemusic.data;

import ihh54.responsivemusic.ResponsiveMusic;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class RmLanguageProvider extends LanguageProvider {
    public RmLanguageProvider(PackOutput output) {
        super(output, ResponsiveMusic.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("config." + ResponsiveMusic.MOD_ID + ".play_continuously", "Play Continuously");
        add("config." + ResponsiveMusic.MOD_ID + ".play_continuously.tooltip", "Whether music will always be played, ignoring vanilla's timing. If false, will play music only when vanilla would also play music.");
        add("config." + ResponsiveMusic.MOD_ID + ".ignore_empty_music", "Ignore Empty Music");
        add("config." + ResponsiveMusic.MOD_ID + ".ignore_empty_music.tooltip", "Whether music will always be played, even if vanilla explicitly disables it (e.g. in Pale Forests).");
        add("config." + ResponsiveMusic.MOD_ID + ".extra_logging", "Extra Logging");
        add("config." + ResponsiveMusic.MOD_ID + ".extra_logging.tooltip", "Whether additional information will be logged. Set this to true if you are developing a music pack.");
    }
}
