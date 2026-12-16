package infrared.fortuna;

import infrared.fortuna.blocks.IFortunaBlock;
import infrared.fortuna.materials.Material;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.world.level.block.Block;

import java.util.ArrayList;
import java.util.List;

public class FortunaColorProvider
{
    public static void initializeBlock(IFortunaBlock block, Material material)
    {
        List<BlockTintSource> sources = new ArrayList<>();
        for (int tint : block.getRequiredTints())
        {
            final int color = tint;
            sources.add(state -> color);
        }

        if (!sources.isEmpty())
            BlockColorRegistry.register(sources, (Block) block);
    }
}
