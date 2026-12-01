package com.rosegold;

import java.util.function.Supplier;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RoseGoldMod.MOD_ID);

    public static final Supplier<CreativeModeTab> ROSE_GOLD_TAB = TABS.register("rose_gold", () ->
            CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.rosegold"))
                    .icon(() -> new ItemStack(ModItems.ROSE_GOLDEN_APPLE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.ROSE_GOLD_ORE.get());
                        output.accept(ModItems.DEEPSLATE_ROSE_GOLD_ORE.get());
                        output.accept(ModItems.ROSE_GOLD_BLOCK.get());
                        output.accept(ModItems.RAW_ROSE_GOLD.get());
                        output.accept(ModItems.ROSE_GOLD_INGOT.get());
                        output.accept(ModItems.ROSE_GOLDEN_APPLE.get());
                    })
                    .build());
}
