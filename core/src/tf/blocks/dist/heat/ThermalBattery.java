package tf.blocks.dist.heat;

import mindustry.world.Block;
import mindustry.gen.Building;
import mindustry.world.blocks.heat.*;

public class ThermalBattery extends Block {
    public int capacity;

    public ThermalBattery(String name) {
        super(name);
    }

    public class ThermalBatteryBuild extends Building implements HeatBlock, HeatConsumer {}
}