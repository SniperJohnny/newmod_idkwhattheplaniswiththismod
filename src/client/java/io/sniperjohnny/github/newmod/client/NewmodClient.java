package io.sniperjohnny.github.newmod.client;

import io.sniperjohnny.github.newmod.moditems.sao.SaoEquipmentItems;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class NewmodClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		SaoEquipmentItems.BLACKWYRM_COAT.geoRenderProvider.setValue(new GeoRenderProvider() {
			private @Nullable BlackwyrmCoatRenderer renderer;

			@Override
			public @Nullable GeoArmorRenderer<?, ?> getGeoArmorRenderer(ItemStack itemStack, EquipmentSlot equipmentSlot) {
				if (renderer == null)
					renderer = new BlackwyrmCoatRenderer();
				return renderer;
			}
		});
	}
}
