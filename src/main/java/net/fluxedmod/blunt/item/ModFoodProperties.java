package net.fluxedmod.blunt.item;

import net.fluxedmod.blunt.sound.ModSounds;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class ModFoodProperties {
    public static final FoodProperties BLUNT = new FoodProperties.Builder().nutrition(0).saturationModifier(0f).build();
    public static final Consumable BLUNT_EFFECT = Consumables.defaultFood()
            .consumeSeconds(30f)
            .animation(ItemUseAnimation.BLOCK)
            .soundAfterConsume(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.BREEZE_JUMP))
            .sound(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(ModSounds.SMOKE_BLUNT.get()))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.NAUSEA, 600), 0.7f))
            .hasConsumeParticles(false)
            .build();
    public static final Consumable LITE_EFFECT = Consumables.defaultFood()
            .consumeSeconds(0.1f)
            .animation(ItemUseAnimation.BLOCK)
            .soundAfterConsume(BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.FLINTANDSTEEL_USE))
            .hasConsumeParticles(false)
            .build();
}
