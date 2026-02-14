package dev.hytalemodding.Components;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import dev.hytalemodding.ExamplePlugin;

import javax.annotation.Nullable;

public class PlayerDruidStatsComponent implements Component<EntityStore> {

    private int Experience;
    private int Level;

    private int SpeedLvl;
    private int HealthLvl;
    private int MagicLevel;
    public static PlayerDruidStatsComponent type;

    public PlayerDruidStatsComponent()
    {
        this.Experience=0;
        this.Level=1;
        this.SpeedLvl=1;
        this.HealthLvl=1;
        this.MagicLevel=0;

    }

    public static ComponentType<EntityStore, PlayerDruidStatsComponent> getComponentType()
    {
        return ExamplePlugin.getInstance().getPlayerDruidStatsComponentType();
    }

    public PlayerDruidStatsComponent(PlayerDruidStatsComponent other)
    {
        this.Experience= other.Experience;
        this.Level= other.Level;
        this.SpeedLvl= other.SpeedLvl;
        this.HealthLvl= other.HealthLvl;
        this.MagicLevel= other.MagicLevel;

    }

    @Nullable
    @Override
    public Component<EntityStore> clone() {
        return new PlayerDruidStatsComponent(this);
    }

    //public static ComponentType<EntityStore,PlayerDruidStatsComponent> getComponentType(){
    //    return ExamplePlugin.getInstance().getPlayerDruidStatsComponentType();
    //}


    public  static  final BuilderCodec<PlayerDruidStatsComponent> CODEC= BuilderCodec.<PlayerDruidStatsComponent>builder(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new)

            .append(
                    new KeyedCodec<Integer>("Experience", Codec.INTEGER),
                    (data, value)-> data.Experience = value,
                    (data)-> data.Experience
            ).add()
            .append(
                    new KeyedCodec<Integer>("Level", Codec.INTEGER),
                    (data, value)-> data.Level = value,
                    (data)-> data.Experience
            ).add()
            .append(
                    new KeyedCodec<Integer>("SpeedLvl", Codec.INTEGER),
                    (data, value)-> data.SpeedLvl = value,
                    (data)-> data.Experience
            ).add()
            .append(
                    new KeyedCodec<Integer>("HealthLvl", Codec.INTEGER),
                    (data, value)-> data.HealthLvl= value,
                    (data)-> data.Experience
            ).add()
            .append(
                    new KeyedCodec<Integer>("MagicLevel", Codec.INTEGER),
                    (data, value)-> data.MagicLevel= value,
                    (data)-> data.Experience
            ).add()

            .build();

    public int getLvl() {
        return  Level;
    }
}
