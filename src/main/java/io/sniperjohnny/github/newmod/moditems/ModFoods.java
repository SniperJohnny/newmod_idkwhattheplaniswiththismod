package io.sniperjohnny.github.newmod.moditems;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.effects.FullfilledEffect;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.function.Function;

public class ModFoods {
    public static final Consumable RAGOUT_RABBIT_STEW_FOOD_CONSUMABLE_COMPONENT = Consumables.defaultFood()
            // The duration is in ticks, 20 ticks = 1 second
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(FullfilledEffect.FULLFILLED, 6 * 20, 1), 1.0f))
            .build();
    public static final Item RAGOUT_RABBIT_STEW = register("ragout_rabbit_stew", Item::new, new Item.Properties().food(new FoodProperties.Builder().build(), RAGOUT_RABBIT_STEW_FOOD_CONSUMABLE_COMPONENT));


    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Newmod.MOD_ID, name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initializeFoods() {

    }
}
