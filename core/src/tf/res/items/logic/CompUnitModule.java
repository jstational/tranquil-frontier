package tf.res.items.logic;

import mindustry.type.Item;

public class CompUnitModule extends Item {
    public int size;

    public CompUnitModule(String name, Color color) {
        super(name, color);
    }

    public CompUnitModule(String name) {
        super(name);
    }

    public static class Cpu extends CompUnitModule {
        public float speed;
        public int threads;

        public Cpu(String name, Color color) {
            super(name, color);
        }

        public Cpu(String name) {
            super(name);
        }

        public enum CpuExtensions {
            shorts, ints, longs,
            floats, doubles,
            vec2, vec4, vec8, lvec2, lvec4, lvec8,
            point2, point4, point8, lpoint2, lpoint4, lpoint8
        }
    }

    public static class Ram extends CompUnitModule {
        public int slots;
        public float speed;

        public Ram(String name, Color color) {
            super(name, color);
        }

        public Ram(String name) {
            super(name);
        }
    }

    public static class Rom extends CompUnitModule {
        public int slots;
        public float speed;

        public Rom(String name, Color color) {
            super(name, color);
        }

        public Rom(String name) {
            super(name);
        }
    }

    public static class Drive extends CompUnitModule {
        public int slots;
        public float speed;

        public Drive(String name, Color color) {
            super(name, color);
        }

        public Drive(String name) {
            super(name);
        }
    }

    public static class Wifi extends CompUnitModule {
        public float speed;

        public Wifi(String name, Color color) {
            super(name, color);
        }

        public Wifi(String name) {
            super(name);
        }
    }
}