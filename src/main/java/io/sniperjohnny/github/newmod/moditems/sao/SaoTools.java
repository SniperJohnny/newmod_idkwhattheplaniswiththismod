package io.sniperjohnny.github.newmod.moditems.sao;

import io.sniperjohnny.github.newmod.moditems.RegisterItems;
import io.sniperjohnny.github.newmod.moditems.ToolMaterials;
import net.minecraft.world.item.Item;

public class SaoTools {
    public static final Item CRYSTALLITE_PICKAXE = RegisterItems.register("crystallite_pickaxe",
            Item::new,
            new Item.Properties().pickaxe(ToolMaterials.CRYSTALLITE_TOOL_MATERIAL, 2f,2f));


    public static void initializeSaoTools(){}
}
