package tf.res.items.logic;

import mindustry.type.Item;

public class CompUnitModule extends Item {
    public int size;

    public static class Cpu extends CompUnitModule {}

    public static class Gpu extends CompUnitModule {}

    public static class Ram extends CompUnitModule {}

    public static class Vram extends CompUnitModule {}

    public static class Rom extends CompUnitModule {}

    public static class Drive extends CompUnitModule {
        public enum DriveTypes {
            ssd, hdd;
        }
    }
}