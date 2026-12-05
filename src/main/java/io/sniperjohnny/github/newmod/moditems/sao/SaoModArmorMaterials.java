package io.sniperjohnny.github.newmod.moditems.sao;

import java.util.Map;

import io.sniperjohnny.github.newmod.Newmod;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public final class SaoModArmorMaterials {
    public static final ResourceKey<EquipmentAsset> BLACKWYRM_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "blackwyrm_coat"));

    // Tune the stats to taste. Roughly "between diamond and netherite".
    public static final ArmorMaterial BLACKWYRM = new ArmorMaterial(
            40,
            Map.of(ArmorType.BOOTS, 3, ArmorType.LEGGINGS, 6, ArmorType.CHESTPLATE, 8, ArmorType.HELMET, 3,
                    ArmorType.BODY, 11),
            15, SoundEvents.ARMOR_EQUIP_NETHERITE, 3.0F, 0.05F,
            ItemTags.REPAIRS_NETHERITE_ARMOR, BLACKWYRM_ASSET);


}
