package tf.blocks.dist.payload;

import mindustry.world.Block;
import mindustry.gen.Building;

public class PayloadBridge extends Block {
    public PayloadBridge(String name) {
        super(name);
    }

    public class PayloadBridgeBuild extends Building {
        transient PayloadBridge block;
    }
}