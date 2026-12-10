package com.thedeathlycow.immersive.storms.client.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.thedeathlycow.immersive.storms.client.world.BlackRainEffect;
import com.thedeathlycow.immersive.storms.config.section.AdvancedSettings;
import com.thedeathlycow.immersive.storms.registry.ISParticleTypes;
import com.thedeathlycow.immersive.storms.world.AttributeMapHolder;
import com.thedeathlycow.immersive.storms.world.Biome2WeatherAttributeMapView;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientLevel.class)
public abstract class ClientLevelMixin implements AttributeMapHolder {
    @Shadow
    @Final
    private ClientPacketListener connection;

    @Override
    public void immersive_storms$rebindAttributeMap(AdvancedSettings data) {
        this.connection.immersive_storms$rebindAttributeMap(data);
    }

    @Override
    public @NonNull Biome2WeatherAttributeMapView immersive_storms$getBiomeToWeatherAttributeMap() {
        return this.connection.immersive_storms$getBiomeToWeatherAttributeMap();
    }

    @WrapOperation(
            method = "tickWeatherEffects",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"
            )
    )
    private void setBlackRainParticleColor(
            ClientLevel instance,
            ParticleOptions particle,
            double x, double y, double z,
            double xd, double yd, double zd,
            Operation<Void> original,
            @Local(name = "rainParticlePosition") BlockPos pos
    ) {
        if (particle == ParticleTypes.RAIN && BlackRainEffect.isBlackRain(instance, pos)) {
            particle = ISParticleTypes.BLACK_RAIN;
        }

        original.call(instance, particle, x, y, z, xd, yd, zd);
    }
}