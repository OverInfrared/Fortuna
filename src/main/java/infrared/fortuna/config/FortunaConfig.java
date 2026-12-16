package infrared.fortuna.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import infrared.fortuna.Fortuna;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FortunaConfig
{
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "fortuna.json";

    public long seed = 42L;

    public List<Integer> materialWeights = new ArrayList<>(List.of(10, 50, 30, 7, 3));
    public List<Integer> fuelWeights     = new ArrayList<>(List.of(10, 80, 10));

    public MaterialTypes materialTypes = new MaterialTypes();

    public boolean debugLogging = false;

    public static class MaterialTypes
    {
        public MaterialWeights copperWeights    = new MaterialWeights(80, 20, 0);
        public MaterialWeights ironWeights      = new MaterialWeights(65, 35, 0);
        public MaterialWeights diamondWeights   = new MaterialWeights(35, 60, 5);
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

    public static FortunaConfig createAndLoad()
    {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        FortunaConfig config = new FortunaConfig();

        if (Files.exists(path))
        {
            try
            {
                String json = Files.readString(path, StandardCharsets.UTF_8);
                FortunaConfig loaded = GSON.fromJson(json, FortunaConfig.class);
                if (loaded != null) config = loaded;
            }
            catch (Exception e)
            {
                Fortuna.LOGGER.error("Failed to read {}, using defaults", FILE_NAME, e);
            }
        }

        config.save(path);
        return config;
    }

    private void save(Path path)
    {
        try
        {
            Files.createDirectories(path.getParent());
            Files.writeString(path, GSON.toJson(this), StandardCharsets.UTF_8);
        }
        catch (IOException e)
        {
            Fortuna.LOGGER.error("Failed to write {}", FILE_NAME, e);
        }
    }
}
