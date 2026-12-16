package infrared.fortuna.recipes;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FortunaRecipeProvider
{
    private final HolderLookup.Provider registries;

    public FortunaRecipeProvider(HolderLookup.Provider registries)
    {
        this.registries = registries;
    }

    private static Recipe.CommonInfo commonInfo()
    {
        return new Recipe.CommonInfo(true);
    }

    private static CraftingRecipe.CraftingBookInfo crafting(CraftingBookCategory category)
    {
        return new CraftingRecipe.CraftingBookInfo(category, "");
    }

    private static AbstractCookingRecipe.CookingBookInfo cooking()
    {
        return new AbstractCookingRecipe.CookingBookInfo(CookingBookCategory.MISC, "");
    }

    public JsonObject smelting(ItemLike input, ItemLike output, float xp, int time)
    {
        SmeltingRecipe recipe = new SmeltingRecipe(commonInfo(), cooking(),
                Ingredient.of(input), new ItemStackTemplate(output.asItem()), xp, time);
        return encodeRecipe(recipe);
    }

    public JsonObject blasting(ItemLike input, ItemLike output, float xp, int time)
    {
        BlastingRecipe recipe = new BlastingRecipe(commonInfo(), cooking(),
                Ingredient.of(input), new ItemStackTemplate(output.asItem()), xp, time);
        return encodeRecipe(recipe);
    }

    public JsonObject shapelessNineFromBlock(ItemLike ingot, ItemLike block)
    {
        ShapelessRecipe recipe = new ShapelessRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                new ItemStackTemplate(ingot.asItem(), 9),
                List.of(Ingredient.of(block)));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedNineToBlock(ItemLike block, ItemLike ingot)
    {
        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                ShapedRecipePattern.of(Map.of('#', Ingredient.of(ingot)), "###", "###", "###"),
                new ItemStackTemplate(block.asItem()));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedTool(ItemLike tool, ItemLike material, String[] pattern)
    {
        Map<Character, Ingredient> key = new HashMap<>();
        key.put('X', Ingredient.of(material));
        key.put('|', Ingredient.of(Items.STICK));

        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                ShapedRecipePattern.of(key, pattern),
                new ItemStackTemplate(tool.asItem()));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedArmor(ItemLike armor, ItemLike material, String[] pattern)
    {
        Map<Character, Ingredient> key = new HashMap<>();
        key.put('X', Ingredient.of(material));

        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                ShapedRecipePattern.of(key, pattern),
                new ItemStackTemplate(armor.asItem()));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedDoor(ItemLike door, ItemLike material)
    {
        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                ShapedRecipePattern.of(Map.of('X', Ingredient.of(material)), "XX", "XX", "XX"),
                new ItemStackTemplate(door.asItem(), 3));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedTrapdoor(ItemLike trapdoor, ItemLike material)
    {
        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.MISC),
                ShapedRecipePattern.of(Map.of('X', Ingredient.of(material)), "XX", "XX"),
                new ItemStackTemplate(trapdoor.asItem(), 2));
        return encodeRecipe(recipe);
    }

    public JsonObject shapedBars(ItemLike bars, ItemLike material)
    {
        ShapedRecipe recipe = new ShapedRecipe(commonInfo(), crafting(CraftingBookCategory.BUILDING),
                ShapedRecipePattern.of(Map.of('X', Ingredient.of(material)), "XXX", "XXX"),
                new ItemStackTemplate(bars.asItem(), 16));
        return encodeRecipe(recipe);
    }

    private JsonObject encodeRecipe(Recipe<?> recipe)
    {
        return Recipe.DIRECT_CODEC
                .encodeStart(registries.createSerializationContext(JsonOps.INSTANCE), recipe)
                .getOrThrow()
                .getAsJsonObject();
    }
}
