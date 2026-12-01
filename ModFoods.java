package com.rosegold;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    /**
     * Сильнее обычного золотого яблока, но слабее зачарованного:
     *  - Регенерация II на 15 с   (золотое: II на 5 с, зачарованное: II на 20 с)
     *  - Поглощение II на 3 мин   (золотое: I на 2 мин, зачарованное: IV на 2 мин)
     *  - Сопротивление урону I на 30 с
     *  - Огнестойкость на 1 мин
     *  Сытость 6 и насыщение 16.8 (у золотого 4 и 9.6).
     */
    public static final FoodProperties ROSE_GOLDEN_APPLE = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(1.4F)
            .alwaysEdible()
            .effect(new MobEffectInstance(MobEffects.REGENERATION, 15 * 20, 1), 1.0F)
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, 180 * 20, 1), 1.0F)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 30 * 20, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 60 * 20, 0), 1.0F)
            .build();
}
