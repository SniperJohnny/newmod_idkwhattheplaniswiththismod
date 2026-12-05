package io.sniperjohnny.github.newmod.moditems;

import io.sniperjohnny.github.newmod.Newmod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public class ArmorMaterials {
    public static final TagKey<Item> REPAIRS_CRYSTALLITE_ARMOR = TagKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "repairs_crystallite_armor"));
    public static final ResourceKey<EquipmentAsset> CRYSTALLITE_ARMOR_MATERIAL_KEY = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "crystallite"));
    public static final ArmorMaterial CRYSTALLITE_ARMOR_MATERIAL = new ArmorMaterial(
            20,
            Map.of(
                    ArmorType.HELMET, 3,
                    ArmorType.CHESTPLATE, 8,
                    ArmorType.LEGGINGS, 6,
                    ArmorType.BOOTS, 3
            ),
            5,
            SoundEvents.ARMOR_EQUIP_IRON,
            0.0F,
            0.0F,
            REPAIRS_CRYSTALLITE_ARMOR,
            CRYSTALLITE_ARMOR_MATERIAL_KEY
    );
    }
