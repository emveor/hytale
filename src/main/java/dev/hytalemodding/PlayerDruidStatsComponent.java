package dev.hytalemodding;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import javax.annotation.Nullable;

/*

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.component.Component;
import com.hypixel.hytale.component.ComponentType;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nullable;

*/

public class PlayerDruidStatsComponent implements Component<EntityStore> {

    private int Experience;
    private int Level;

    private int SpeedLvl;
    private int HealthLvl;
    private int MagicLevel;
    private static ComponentType<EntityStore, PlayerDruidStatsComponent> type = new ComponentType<EntityStore, PlayerDruidStatsComponent>();

    public static ComponentType<EntityStore, PlayerDruidStatsComponent> getComponentType()
    {
        if (type == null) throw new IllegalStateException("FlyComponent not registered! Call setup() first.");
        return type;
    }
    public static void setComponentType(ComponentType<EntityStore, PlayerDruidStatsComponent> type) { PlayerDruidStatsComponent.type = type; }

    public int getValue()
    {
        return Level;
    }


    /*
    public static void setComponentType(ComponentType<EntityStore, PlayerDruidStatsComponent> SetType){
        type = SetType;
    }





 */



    public PlayerDruidStatsComponent()
    {
        this.Experience=0;
        this.Level=1;
        this.SpeedLvl=1;
        this.HealthLvl=1;
        this.MagicLevel=0;
        type= new ComponentType<EntityStore, PlayerDruidStatsComponent>();
    }

    public PlayerDruidStatsComponent(PlayerDruidStatsComponent other)
    {
        this.Experience= other.Experience;
        this.Level= other.Level;
        this.SpeedLvl= other.SpeedLvl;
        this.HealthLvl= other.HealthLvl;
        this.MagicLevel= other.MagicLevel;
        type= new ComponentType<EntityStore, PlayerDruidStatsComponent>();
    }

    @Nullable
    @Override
    public Component<EntityStore> clone() {
        return new PlayerDruidStatsComponent(this);
    }



    public  static  final BuilderCodec<PlayerDruidStatsComponent> CODEC= BuilderCodec
            .builder(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new)
            //.<PlayerDruidStatsComponent>builder(PlayerDruidStatsComponent.class, PlayerDruidStatsComponent::new)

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

}
