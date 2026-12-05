package io.sniperjohnny.github.newmod.moditems.sao;

import io.sniperjohnny.github.newmod.effects.FullfilledEffect;
import io.sniperjohnny.github.newmod.moditems.RegisterItems;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class SaoFoods {
    public static final Consumable RAGOUT_RABBIT_STEW_FOOD_CONSUMABLE_COMPONENT = Consumables.defaultFood()
            // The duration is in ticks, 20 ticks = 1 second
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(FullfilledEffect.FULLFILLED, 6 * 20, 1), 1.0f))
            .build();
    public static final Item RAGOUT_RABBIT_STEW = RegisterItems.register("ragout_rabbit_stew", Item::new, new Item.Properties().food(new FoodProperties.Builder().build(), RAGOUT_RABBIT_STEW_FOOD_CONSUMABLE_COMPONENT));

    public static void initializeSAOFoods() {

    }
}
