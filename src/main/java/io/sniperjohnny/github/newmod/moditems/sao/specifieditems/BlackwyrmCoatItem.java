package io.sniperjohnny.github.newmod.moditems.sao.specifieditems;

import java.util.function.Consumer;
import net.minecraft.world.item.Item;
import org.apache.commons.lang3.mutable.MutableObject;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.manager.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.util.GeckoLibUtil;

public class BlackwyrmCoatItem extends Item implements GeoItem {
    private static final RawAnimation IDLE   = RawAnimation.begin().thenLoop("idle");
    private static final RawAnimation WALK   = RawAnimation.begin().thenLoop("walk");
    private static final RawAnimation SPRINT = RawAnimation.begin().thenLoop("sprint");
    private static final RawAnimation FLARE  = RawAnimation.begin().thenPlay("flare");

    /**
     * Set by NewmodClient (src/client). Typed as Object and consumed raw so this common class
     * never references client-only renderer types in a split-sources setup.
     */
    public final MutableObject<Object> geoRenderProvider = new MutableObject<>();

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public BlackwyrmCoatItem(Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings({"rawtypes", "unchecked"})
    public void createGeoRenderer(Consumer consumer) {
        if (this.geoRenderProvider.getValue() != null)
            consumer.accept(this.geoRenderProvider.getValue());
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<BlackwyrmCoatItem>("main", 4, test -> {
            if (!test.isMoving())
                return test.setAndContinue(IDLE);
            return test.setAndContinue(Boolean.TRUE.equals(test.getData(DataTickets.SPRINTING)) ? SPRINT : WALK);
        }).triggerableAnim("flare", FLARE));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
