package tf.blocks.dist.item;

import mindustry.world.Block;
import mindustry.gen.Building;

public class ItemDriver extends Block {
    public ItemDriver(String name) {
        super(name);
    }

    public class ItemDriverBuild extends Building {
        transient ItemDriver block;
    }
}