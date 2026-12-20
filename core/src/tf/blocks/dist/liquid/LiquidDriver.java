package tf.blocks.dist.liquid;

import mindustry.world.Block;
import mindustry.gen.Building;

public class LiquidDriver extends Block {
    public LiquidDriver(String name) {
        super(name);
    }

    public class LiquidDriverBuild extends Building {
        transient LiquidDriver block;
    }
}