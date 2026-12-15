package tf.blocks.dist.item;

public class ItemDriver extends Block {
    public ItemDriver(String name) {
        super(name);
    }

    public class ItemDriverBuild extends Building {
        public ItemDriver block;
    }
}