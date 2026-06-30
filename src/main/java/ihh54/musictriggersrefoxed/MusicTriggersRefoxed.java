package ihh54.musictriggersrefoxed;

import ihh54.musictriggersrefoxed.condition.IsMainMenuTriggerCondition;
import ihh54.musictriggersrefoxed.condition.IsWinScreenTriggerCondition;
import ihh54.musictriggersrefoxed.condition.TriggerConditionRegistry;
import ihh54.musictriggersrefoxed.data.MtrMusicTriggerProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.InitializeClientRegistriesEvent;
import net.neoforged.neoforge.client.event.sound.PlaySoundEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(value = MusicTriggersRefoxed.MOD_ID, dist = Dist.CLIENT)
public class MusicTriggersRefoxed {
    public static final String MOD_ID = "musictriggersrefoxed";

    public MusicTriggersRefoxed(IEventBus bus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        bus.addListener(AddClientReloadListenersEvent.class, this::addClientReloadListeners);
        bus.addListener(GatherDataEvent.Client.class, this::gatherDataClient);
        bus.addListener(InitializeClientRegistriesEvent.class, this::initializeClientRegistries);
        NeoForge.EVENT_BUS.addListener(PlaySoundEvent.class, this::playSound);
    }

    private void addClientReloadListeners(AddClientReloadListenersEvent event) {
        event.addListener(MusicTriggerManager.ID, MusicTriggerManager.INSTANCE);
    }

    private void gatherDataClient(GatherDataEvent.Client event) {
        event.addProvider(new MtrMusicTriggerProvider(event.getGenerator().getPackOutput(), event.getLookupProvider()));
    }

    private void initializeClientRegistries(InitializeClientRegistriesEvent event) {
        TriggerConditionRegistry.register(IsMainMenuTriggerCondition.ID, IsMainMenuTriggerCondition.CODEC);
        TriggerConditionRegistry.register(IsWinScreenTriggerCondition.ID, IsWinScreenTriggerCondition.CODEC);
    }

    private void playSound(PlaySoundEvent event) {
        MtrMusicManager.INSTANCE.onPlaySound(event);
    }
}
