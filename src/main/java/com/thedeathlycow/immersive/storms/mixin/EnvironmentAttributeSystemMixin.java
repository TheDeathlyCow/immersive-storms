package com.thedeathlycow.immersive.storms.mixin;

import com.thedeathlycow.immersive.storms.world.Biome2WeatherAttributeMapView;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.WeatherAttributes;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnvironmentAttributeSystem.Builder.class)
public class EnvironmentAttributeSystemMixin {
    @Inject(
            method = "addDynamicLayers",
            at = @At("TAIL")
    )
    private void injectWeatherLayers(Level level, CallbackInfoReturnable<EnvironmentAttributeSystem.Builder> cir) {
        if (level.canHaveWeather()) {
            Biome2WeatherAttributeMapView.addDefaultLayers(
                    (EnvironmentAttributeSystem.Builder) (Object) this,
                    level.registryAccess().lookupOrThrow(Registries.ENVIRONMENT_ATTRIBUTE),
                    WeatherAttributes.WeatherAccess.from(level),
                    Biome2WeatherAttributeMapView.AttributeAccess.from(level),
                    level
            );
        }
    }
}