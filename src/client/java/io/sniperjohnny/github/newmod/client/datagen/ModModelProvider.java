package io.sniperjohnny.github.newmod.client.datagen;

import io.sniperjohnny.github.newmod.moditems.ModResources;
import io.sniperjohnny.github.newmod.moditems.sao.SaoFoods;
import io.sniperjohnny.github.newmod.moditems.sao.SaoResources;
import io.sniperjohnny.github.newmod.moditems.sao.SaoTools;
import io.sniperjohnny.github.newmod.moditems.sao.SaoWeapons;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(SaoFoods.RAGOUT_RABBIT_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModResources.ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SaoWeapons.DARK_REPULSOR, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SaoTools.CRYSTALLITE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SaoResources.CRYSTALLITE_INGOT, ModelTemplates.FLAT_HANDHELD_ITEM);

    }
}
