package io.sniperjohnny.github.newmod.moditems.sao.modcreativemodetabs;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.moditems.ModResources;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class SaoResourceCreativeModeTab {
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "sao_resources_creative_tab")
    );
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(ModResources.ROCK))
            .title(Component.translatable("sao.resourcegroup.newmod"))
            .displayItems((params, output) -> {
                output.accept(ModResources.ROCK);

            })
            .build();

    public static void registerCreativemodeTab() {
        // Register the group.
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }
}
