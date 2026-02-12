package dev.hytalemodding;

import com.hypixel.hytale.logger.HytaleLogger;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.commands.ExampleCommand;
import dev.hytalemodding.commands.OpenTestGuiCommand;
import dev.hytalemodding.events.ExampleEvent;

import javax.annotation.Nonnull;

public class ExamplePlugin extends JavaPlugin {


    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();
    private static boolean componentsRegistered = false;

    public ExamplePlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }



    @Override
    protected void setup() {

        if (componentsRegistered) {
            LOGGER.atSevere().log("COMPONENT HAD BEEN ALREADY REGISTERED");
            return;
        }

        LOGGER.atSevere().log("REGISTERING COMPONENT");


        ComponentType<EntityStore, PlayerDruidStatsComponent> type = getEntityStoreRegistry()
                .registerComponent(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new);
        PlayerDruidStatsComponent.setComponentType(type);


        //this.getCommandRegistry().registerCommand(new OpenTestGuiCommand("UI","TEST UI"));
        componentsRegistered = true;
        this.getCommandRegistry().registerCommand(new ExampleCommand("example", "An example command"));

        /*
        this.druidStatsComponent = this.getEntityStoreRegistry()
                .registerComponent(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new);
*/


        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
    }
    //public ComponentType<EntityStore, PlayerDruidStatsComponent> get
}