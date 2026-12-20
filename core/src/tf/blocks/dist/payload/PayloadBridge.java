package tf.blocks.dist.payload;

import mindustry.world.Block;
import mindustry.gen.Building;

public class PayloadBridge extends Block {
    public int range;
    public TextureRegion endRegion;
    public TextureRegion bridgeRegion;
    public TextureRegion arrowRegion;
    
    public PayloadBridgeBuild lastBuild;

    public PayloadBridge(String name) {
        super(name);
    }

    public class PayloadBridgeBuild extends Building {}
}