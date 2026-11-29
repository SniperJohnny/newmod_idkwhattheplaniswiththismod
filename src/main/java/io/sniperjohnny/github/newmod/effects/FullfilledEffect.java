package io.sniperjohnny.github.newmod.effects;

import io.sniperjohnny.github.newmod.Newmod;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class FullfilledEffect extends MobEffect {
    protected FullfilledEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xe9b8b3);
    }
    // Called every tick to check if the effect can be applied or not
    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        // In our case, we just make it return true so that it applies the effect every tick
        return true;
        }


    // Called when the effect is applied.
    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        if (entity instanceof Player) {
            ((Player) entity).getFoodData().setSaturation(300f);
            ((Player) entity).getFoodData().setFoodLevel(300);
        }

        return super.applyEffectTick(level, entity, amplifier);
    }
    public static final Holder<MobEffect> FULLFILLED =
            Registry.registerForHolder(BuiltInRegistries.MOB_EFFECT, Identifier.fromNamespaceAndPath(Newmod.MOD_ID, "fullfilled"), new FullfilledEffect());
    public static void registerFullfilledEffect() {

    }
}
