package tf.blocks.dist.heat;

import arc.graphics.g2d.TextureRegion;

import mindustry.world.Block;
import mindustry.world.blocks.heat.*;
import mindustry.gen.Building;

public class HeatBridge extends Block {
    public int range;
    public TextureRegion endRegion;
    public TextureRegion bridgeRegion;
    public TextureRegion arrowRegion;
    
    public HeatBridgeBuild lastBuild;

    public HeatBridge(String name) {
        super(name);
    }

    public class HeatBridgeBuild extends Building implements HeatBlock, HeatConsumer {}
}