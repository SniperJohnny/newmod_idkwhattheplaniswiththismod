package io.sniperjohnny.github.newmod;

import io.sniperjohnny.github.newmod.effects.FullfilledEffect;
import io.sniperjohnny.github.newmod.moditems.ModFoods;
import io.sniperjohnny.github.newmod.moditems.ModPotions;
import io.sniperjohnny.github.newmod.moditems.ModResources;
import io.sniperjohnny.github.newmod.moditems.modcreativemodetabs.FoodCreativeModeTab;
import io.sniperjohnny.github.newmod.moditems.modcreativemodetabs.PotionsCreativeModeTab;
import io.sniperjohnny.github.newmod.moditems.modcreativemodetabs.ResourceCreativeModeTab;
import io.sniperjohnny.github.newmod.moditems.sao.*;
import io.sniperjohnny.github.newmod.moditems.sao.modcreativemodetabs.*;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Newmod implements ModInitializer {
	public static final String MOD_ID = "newmod";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		registerItems();
		registerCreativeModeTab();
		registerEffects();
	}
	private void registerEffects() {
		FullfilledEffect.registerFullfilledEffect();
	}
	private void registerItems() {
		ModResources.initializeResources();
		ModPotions.registerPotions();
		ModFoods.initializeFoods();
		SaoEquipmentItems.initializeEquipmentItems();
		SaoFoods.initializeSAOFoods();
		SaoResources.initializeSAOResources();
		SaoTools.initializeSaoTools();
		SaoWeapons.initializeSaoWeapons();
	}
	private void registerCreativeModeTab() {
		FoodCreativeModeTab.registerCreativemodeTab();
		ResourceCreativeModeTab.registerCreativemodeTab();
		PotionsCreativeModeTab.registerCreativemodeTab();

		//Sao Items
		SaoFoodCreativeModeTab.registerCreativemodeTab();
		SaoResourceCreativeModeTab.registerCreativemodeTab();
		SaoToolsCreativeModeTabs.registerCreativemodeTab();
		SaoPotionsCreativeModeTab.registerCreativemodeTab();
		SaoWeaponsCreativeModeTabs.registerCreativemodeTab();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
