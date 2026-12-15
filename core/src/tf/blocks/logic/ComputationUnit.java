package tf.blocks.logic;

import mindustry.world.Block;
import mindustry.gen.Building;

import arc.struct.Seq;

import tf.res.items.logic.CompUnitModule;

public class ComputationUnit extends Block {
    public int slots;

    public ComputationUnit(String name) {
        super(name);
    }

    public class ComputationUnitBuild extends Building {
        public ComputationUnit block;
    }
}