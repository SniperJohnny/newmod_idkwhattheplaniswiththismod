package io.sniperjohnny.github.newmod.moditems.sao.modcreativemodetabs;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.moditems.sao.SaoFoods;
import io.sniperjohnny.github.newmod.moditems.sao.SaoTools;
import io.sniperjohnny.github.newmod.moditems.sao.SaoWeapons;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class SaoWeaponsCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "sao_weapons_creative_tab")
    );
    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricItemGroup.builder()
            .icon(() -> new ItemStack(SaoWeapons.DARK_REPULSOR))
            .title(Component.translatable("sao.weaponsgroup.newmod"))
            .displayItems((params, output) -> {
                output.accept(SaoWeapons.DARK_REPULSOR);

            })
            .build();

    public static void registerCreativemodeTab() {
        // Register the group.
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_CREATIVE_TAB_KEY, CUSTOM_CREATIVE_TAB);
    }
}
