package io.sniperjohnny.github.newmod.client.datagen;

import io.sniperjohnny.github.newmod.moditems.ModFoods;
import io.sniperjohnny.github.newmod.moditems.ModResources;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.renderer.item.ItemModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(ModFoods.RAGOUT_RABBIT_STEW, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModResources.ROCK, ModelTemplates.FLAT_ITEM);

    }
}
