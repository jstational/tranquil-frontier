package tf.blocks.logic;

import mindustry.world.Block;
import mindustry.gen.Building;

import arc.struct.Seq;

import tf.res.items.logic.CompUnitModule;
import tf.logic.Texecutor;

public class ComputationUnit extends Block {
    public int slots;

    public ComputationUnit(String name) {
        super(name);
    }

    public class ComputationUnitBuild extends Building {
        transient ComputationUnit block;
        public Seq<CompUnitModule> modules;

        public Texecutor executor;
    }
}