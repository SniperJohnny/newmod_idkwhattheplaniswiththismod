package io.sniperjohnny.github.newmod.moditems.sao;

import io.sniperjohnny.github.newmod.moditems.RegisterItems;
import io.sniperjohnny.github.newmod.moditems.sao.specifieditems.BlackwyrmCoatItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.equipment.ArmorType;

public class SaoEquipmentItems {
    public static final BlackwyrmCoatItem BLACKWYRM_COAT = RegisterItems.register("blackwyrm_coat",BlackwyrmCoatItem::new,
            new Item.Properties()
                    .humanoidArmor(SaoModArmorMaterials.BLACKWYRM, ArmorType.CHESTPLATE)
                    .rarity(Rarity.EPIC));



    public static void initializeEquipmentItems() {

    }

}
