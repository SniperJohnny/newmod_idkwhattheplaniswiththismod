package io.sniperjohnny.github.newmod.moditems;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.effects.FullfilledEffect;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;

public class ModPotions {
    public static final Holder<Potion> TATER_POTION =
            Registry.registerForHolder(
                    BuiltInRegistries.POTION,
                    Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "tater"),
                    new Potion("fullfilled",
                            new MobEffectInstance(
                                    FullfilledEffect.FULLFILLED,
                                    3600, 2)));

    public static void registerBrewingRecipies() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.addMix(
                    Potions.WATER,
                    ModResources.ROCK,
                    TATER_POTION
            );
        });
    }
    public static void registerPotions() {
        registerBrewingRecipies();
    }
}
