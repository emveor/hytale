package dev.hytalemodding.commands;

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

import static com.hypixel.hytale.server.npc.asset.builder.InstructionType.Component;

public class ExampleCommand extends AbstractPlayerCommand {

    public ExampleCommand() {
        super("example", "An example command");
    }

    @Override
    protected void execute(@NonNullDecl CommandContext commandContext, @NonNullDecl Store<EntityStore> store, @NonNullDecl Ref<EntityStore> ref, @NonNullDecl PlayerRef playerRef, @NonNullDecl World world) {
        Player player = (Player)store.getComponent(ref, Player.getComponentType()); //store.getComponent(ref, Player.getComponentType());

        assert player != null;
        if(null == store.getComponent(ref,PlayerDruidStatsComponent.getComponentType()))
        {
            PlayerDruidStatsComponent druidStats = new PlayerDruidStatsComponent();
            store.addComponent(ref, PlayerDruidStatsComponent.getComponentType(), druidStats);
            playerRef.sendMessage(Message.raw("DRUID STATS SET!"));
        }else {
            playerRef.sendMessage(Message.raw("IT ALREADY EXISTS!"));
        }

    }


}
