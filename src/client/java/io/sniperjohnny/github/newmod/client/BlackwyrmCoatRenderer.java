package io.sniperjohnny.github.newmod.client;

import io.sniperjohnny.github.newmod.Newmod;
import io.sniperjohnny.github.newmod.moditems.sao.specifieditems.BlackwyrmCoatItem;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

/** Resolves to assets/newmod/geckolib/{models,animations}/item/blackwyrm_coat.* and textures/item/blackwyrm_coat.png */
public class BlackwyrmCoatRenderer extends GeoArmorRenderer<BlackwyrmCoatItem, HumanoidRenderState> {
    public BlackwyrmCoatRenderer() {
        super(new DefaultedItemGeoModel<>(Newmod.id("blackwyrm_coat")));
    }
}
