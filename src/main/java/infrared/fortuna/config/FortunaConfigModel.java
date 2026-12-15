package infrared.fortuna.config;

import io.wispforest.owo.config.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Modmenu(modId = "fortuna")
@Config(name = "fortuna-config", wrapperName = "FortunaConfig")
public class FortunaConfigModel
{
    @SectionHeader("Fortuna")
    public long seed = 42L;

    @SectionHeader("Ore Generation")
    public List<Integer> materialWeights = new ArrayList<>(List.of(10, 50, 30, 7, 3));
    public List<Integer> fuelWeights     = new ArrayList<>(List.of(10, 80, 10));

    @SectionHeader("Material Types")
    @Nest
    public MaterialTypes materialTypes = new MaterialTypes();

    @SectionHeader("Debug")
    public boolean debugLogging = false;

    /**
     * Per mining-level distribution of material forms (ingot / gem / special).
     * These are the weights fed to the chooser in MaterialChain; a weight of 0
     * disables that form for the level.
     */
    public static class MaterialTypes
    {
        @Nest
        public MaterialWeights copperWeights    = new MaterialWeights(80, 20, 0);
        @Nest
        public MaterialWeights ironWeights      = new MaterialWeights(65, 35, 0);
        @Nest
        public MaterialWeights diamondWeights   = new MaterialWeights(35, 60, 5);
        @Nest
        public MaterialWeights netheriteWeights = new MaterialWeights(33, 33, 33);
    }

    public static class MaterialWeights
    {
        public int ingot;
        public int gem;
        public int special;

        public MaterialWeights() {}

        public MaterialWeights(int ingot, int gem, int special)
        {
            this.ingot   = ingot;
            this.gem     = gem;
            this.special = special;
        }
    }
}
