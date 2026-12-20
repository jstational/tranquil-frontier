package tf.res.items.logic;

import arc.graphics.Color;

import mindustry.type.Item;

public class Cable extends Item {
    public float speed;
    public int slots;

    public Cable(String name, Color color) {
        super(name, color);
    }

    public Cable(String name) {
        super(name);
    }
}