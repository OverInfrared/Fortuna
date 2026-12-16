package infrared.fortuna.blocks;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.FloatProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

public class FortunaBlockLootProvider extends BlockLootSubProvider
{
    private final HolderLookup.Provider registries;

    public FortunaBlockLootProvider(HolderLookup.Provider registries)
    {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context(registries));
        this.registries = registries;
    }

    private static LootTableSubProvider.Context context(HolderLookup.Provider registries)
    {
        return new LootTableSubProvider.Context()
        {
            @Override
            public Holder.Reference<LootTable> accept(ResourceKey<LootTable> key, LootTable.Builder builder) { return null; }

            @Override
            public <S> HolderGetter<S> lookup(ResourceKey<? extends Registry<? extends S>> key) { return registries.lookupOrThrow(key); }

            @Override
            public <S> Stream<Holder.Reference<S>> listContextElements(ResourceKey<? extends Registry<? extends S>> key) { return registries.lookupOrThrow(key).listElements(); }
        };
    }

    public LootTable.Builder createMultiOreDrop(Block block, Item item, FloatProvider countRange, Function<Holder<Enchantment>, LootItemConditionalFunction.Builder<?>> bonusFunction)
    {
        HolderLookup.RegistryLookup<Enchantment> registryLookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(
                block,
                this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(ContextIntProviders.between((int) countRange.min(), (int) countRange.max())))
                                .apply(bonusFunction.apply(registryLookup.getOrThrow(Enchantments.FORTUNE)))
                )
        );
    }

    @Override
    public void generate()
    {

    }
}
