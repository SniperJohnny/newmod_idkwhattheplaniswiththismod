package io.sniperjohnny.github.newmod.moditems;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;

public class ToolMaterials {
    public static final ToolMaterial CRYSTALLITE_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            1025,
            6.0f,
            3.5f,
        40,
        ArmorMaterials.REPAIRS_CRYSTALLITE_ARMOR
    );
}
