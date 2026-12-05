package io.sniperjohnny.github.newmod.moditems.sao;

import io.sniperjohnny.github.newmod.moditems.RegisterItems;
import io.sniperjohnny.github.newmod.moditems.ToolMaterials;
import net.minecraft.world.item.Item;

public class SaoWeapons {
    public static final Item DARK_REPULSOR = RegisterItems.register("dark_repulsor",Item::new, new Item.Properties().sword(ToolMaterials.CRYSTALLITE_TOOL_MATERIAL, 10f, 10f));


    public static void initializeSaoWeapons(){}
}
