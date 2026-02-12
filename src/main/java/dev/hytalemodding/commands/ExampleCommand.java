package dev.hytalemodding.commands;

import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.AbstractCommand;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.entity.entities.Player;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.PlayerDruidStatsComponent;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;


import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class ExampleCommand extends AbstractPlayerCommand {

    private ComponentType<EntityStore, PlayerDruidStatsComponent> druidStatsComponent;

    private static boolean componentsRegistered = false;

    public ExampleCommand(String name, String description) {
        super(name, description);
    }

    @Override
    protected void execute(@NonNullDecl CommandContext commandContext, @NonNullDecl Store<EntityStore> store, @NonNullDecl Ref<EntityStore> ref, @NonNullDecl PlayerRef playerRef, @NonNullDecl World world) {

        playerRef.sendMessage(Message.raw("TEST!"));
        if (componentsRegistered) {
            playerRef.sendMessage(Message.raw("COMPONENT HAD BEEN ALREADY REGISTERED"));
            return;
        }

        playerRef.sendMessage(Message.raw("REGISTERING COMPONENT"));

        ComponentType<EntityStore, PlayerDruidStatsComponent> type = getEntityStoreRegistry()
                .registerComponent(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new);
        PlayerDruidStatsComponent.setComponentType(type);





        //Player player = store.getComponent(ref, Player.getComponentType());
        //PlayerDruidStatsComponent druidStats = store.getComponent(ref, PlayerDruidStatsComponent.getComponentType());

        //store.addComponent(ref,PlayerDruidStatsComponent.getComponentType(), new PlayerDruidStatsComponent());


        //PlayerDruidStatsComponent druidStats = new PlayerDruidStatsComponent();
        //store.addComponent(ref, PlayerDruidStatsComponent.getComponentType(), druidStats);



        //playerRef.sendMessage(Message.raw("DRUID STATS SET!"));
        //return CompletableFuture.completedFuture(null);
    }


}
