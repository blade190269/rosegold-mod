package com.rosegold;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(RoseGoldMod.MOD_ID);

    // Те же характеристики, что у обычной золотой руды (нужна железная кирка).
    public static final DeferredBlock<Block> ROSE_GOLD_ORE = BLOCKS.registerSimpleBlock(
            "rose_gold_ore",
            BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_ORE));

    public static final DeferredBlock<Block> DEEPSLATE_ROSE_GOLD_ORE = BLOCKS.registerSimpleBlock(
            "deepslate_rose_gold_ore",
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_GOLD_ORE));

    public static final DeferredBlock<Block> ROSE_GOLD_BLOCK = BLOCKS.registerSimpleBlock(
            "rose_gold_block",
            BlockBehaviour.Properties.ofFullCopy(Blocks.GOLD_BLOCK).mapColor(MapColor.COLOR_PINK));
}
