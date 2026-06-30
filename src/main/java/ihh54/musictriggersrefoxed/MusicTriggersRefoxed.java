package ihh54.musictriggersrefoxed;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = MusicTriggersRefoxed.MODID, dist = Dist.CLIENT)
public class MusicTriggersRefoxed {
    public static final String MODID = "musictriggersrefoxed";

    public MusicTriggersRefoxed(IEventBus modEventBus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
