package dev.hytalemodding;

import com.hypixel.hytale.builtin.portals.PortalsPlugin;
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
    private static ExamplePlugin  instance;
    private ComponentType<EntityStore, PlayerDruidStatsComponent> druidStatsComponentType;
    public ExamplePlugin(@Nonnull JavaPluginInit init) {
        super(init);
    }

    public static ExamplePlugin getInstance()
    {
        return  instance;
    }


    @Override
    protected void setup() {
        instance = this;

        this.druidStatsComponentType = this.getEntityStoreRegistry().registerComponent(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new);
        this.getCommandRegistry().registerCommand(new ExampleCommand());

        this.getEventRegistry().registerGlobal(PlayerReadyEvent.class, ExampleEvent::onPlayerReady);
    }

    public ComponentType<EntityStore, PlayerDruidStatsComponent> getPlayerDruidStatsComponentType() {
        return this.druidStatsComponentType;
    }
}