package infrared.fortuna;

import infrared.fortuna.blocks.IFortunaBlock;
import infrared.fortuna.blocks.ModBlocks;
import net.fabricmc.api.ClientModInitializer;

public class FortunaClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		for (IFortunaBlock block : ModBlocks.getRegisteredBlocks().values()) {
			FortunaColorProvider.initializeBlock(block, block.getDynamicProperties().material());
		}
	}
}
