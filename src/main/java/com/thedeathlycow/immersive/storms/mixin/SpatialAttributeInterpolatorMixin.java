package com.thedeathlycow.immersive.storms.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.thedeathlycow.immersive.storms.world.AttributeMapHolder;
import net.minecraft.core.Holder;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.SpatialAttributeInterpolator;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpatialAttributeInterpolator.class)
public class SpatialAttributeInterpolatorMixin {
    @WrapOperation(method = "lambda$sampleBiomes$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/attribute/SpatialAttributeInterpolator;accumulate(DLnet/minecraft/world/attribute/EnvironmentAttributeMap;)Lnet/minecraft/world/attribute/SpatialAttributeInterpolator;"))
    private SpatialAttributeInterpolator applyClearWeatherMaps(
            SpatialAttributeInterpolator instance,
            double weight,
            EnvironmentAttributeMap attributes,
            Operation<SpatialAttributeInterpolator> original,
            @Local(name = "biome") Holder<Biome> biome,
            @Local(name = "biomeResolver") BiomeResolver biomeResolver
    ) {
        if (biomeResolver instanceof AttributeMapHolder mapHolder) {
            attributes = mapHolder.immersive_storms$getBiomeToWeatherAttributeMap().getClearWeatherMap(biome.value(), attributes);
        }

        return original.call(instance, weight, attributes);
    }
}