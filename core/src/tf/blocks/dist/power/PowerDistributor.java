package tf.blocks.distribution.power;

import mindustry.world.blocks.power.*;
import mindustry.gen.Building;

// supplies power to every block in range
public class PowerDistributor extends PowerBlock {
    public int range;
    public float tranferCap;

    public PowerDistibutor(String name) {
        super(name);
    }

    public class PowerDistributorBuild extends Building {}
}
