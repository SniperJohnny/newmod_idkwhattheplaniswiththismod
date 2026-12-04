package io.sniperjohnny.github.newmod.moditems.modcreativemodetabs;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.moditems.ModFoods;
import io.sniperjohnny.github.newmod.moditems.ModPotions;
import io.sniperjohnny.github.newmod.moditems.ModResources;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.ItemLike;

public class PotionsCreativeModeTab {
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "potions_creative_tab")
    );
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(PotionContents.createItemStack(Items.POTION, ModPotions.TATER_POTION).getItemHolder()))
            .title(Component.translatable("potionsgroup.newmod"))
            .displayItems((params, output) -> {
                output.accept(PotionContents.createItemStack(Items.POTION, ModPotions.TATER_POTION));
                output.accept(PotionContents.createItemStack(Items.SPLASH_POTION, ModPotions.TATER_POTION));
                output.accept(PotionContents.createItemStack(Items.LINGERING_POTION, ModPotions.TATER_POTION));


            })
            .build();

    public static void registerCreativemodeTab() {
        // Register the group.
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }
}
