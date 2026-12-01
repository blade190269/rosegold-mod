package com.rosegold;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(RoseGoldMod.MOD_ID)
public class RoseGoldMod {
    public static final String MOD_ID = "rosegold";

    public RoseGoldMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);
    }
}
