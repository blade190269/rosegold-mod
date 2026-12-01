package com.rosegold;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RoseGoldMod.MOD_ID);

    public static final DeferredItem<Item> RAW_ROSE_GOLD = ITEMS.registerSimpleItem("raw_rose_gold");
    public static final DeferredItem<Item> ROSE_GOLD_INGOT = ITEMS.registerSimpleItem("rose_gold_ingot");

    public static final DeferredItem<Item> ROSE_GOLDEN_APPLE = ITEMS.registerSimpleItem(
            "rose_golden_apple",
            new Item.Properties().food(ModFoods.ROSE_GOLDEN_APPLE).rarity(Rarity.RARE));

    // Предметы-блоки
    public static final DeferredItem<BlockItem> ROSE_GOLD_ORE = ITEMS.registerSimpleBlockItem(ModBlocks.ROSE_GOLD_ORE);
    public static final DeferredItem<BlockItem> DEEPSLATE_ROSE_GOLD_ORE = ITEMS.registerSimpleBlockItem(ModBlocks.DEEPSLATE_ROSE_GOLD_ORE);
    public static final DeferredItem<BlockItem> ROSE_GOLD_BLOCK = ITEMS.registerSimpleBlockItem(ModBlocks.ROSE_GOLD_BLOCK);
}
