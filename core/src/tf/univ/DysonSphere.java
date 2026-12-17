package tf.univ;

// make it realistic even though its simple internally
public class DysonSphere {
    // more expensive when its thermal
    public static class DysonSpherePanel {
        public boolean thermal; // produce heat, else power
        public int subpanels; // limit 1000, if thermal, 750
        public int powerDensity; 
        public int output;
        public float eff;
    }
}