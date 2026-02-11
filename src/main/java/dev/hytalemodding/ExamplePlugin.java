package dev.hytalemodding;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.commands.ExampleCommand;
import dev.hytalemodding.commands.OpenTestGuiCommand;
import dev.hytalemodding.events.ExampleEvent;

import javax.annotation.Nonnull;

public class ExamplePlugin extends JavaPlugin {

    public ExamplePlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    private ComponentType<EntityStore, PlayerDruidStatsComponent> druidStatsComponent;

    @Override
    protected void setup() {
        this.getCommandRegistry().registerCommand(new OpenTestGuiCommand("UI","TEST UI"));
        this.getCommandRegistry().registerCommand(new ExampleCommand("example", "An example command"));

        this.druidStatsComponent = this.getEntityStoreRegistry()
                .registerComponent(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new);



        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
    }
    //public ComponentType<EntityStore, PlayerDruidStatsComponent> get
}