package com.thedeathlycow.immersive.storms.client.particle;

import com.thedeathlycow.immersive.storms.client.mixin.client.accessor.MutableSpriteSetAccessor;
import com.thedeathlycow.immersive.storms.client.mixin.client.accessor.ParticleResourcesAccessor;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;

import java.util.Objects;

public final class ParticleProviderHelper {
    public static <T extends ParticleOptions> void register(final ParticleType<T> type, final ParticleProvider<T> provider) {
        Registry.register(BuiltInClientRegistries.PARTICLE_PROVIDER, particleTypeKey(type), provider);
    }

    public static <T extends ParticleOptions> void register(final ParticleType<T> type, final ParticleResources.SpriteParticleRegistration<T> provider) {
        ResourceKey<ParticleProvider<?>> key = particleTypeKey(type);
        ParticleResources.MutableSpriteSet sprites = MutableSpriteSetAccessor.invokeInit();
        ParticleResourcesAccessor.getSpriteSets().put(key, sprites);
        Registry.register(BuiltInClientRegistries.PARTICLE_PROVIDER, key, provider.create(sprites));
    }

    private static ResourceKey<ParticleProvider<?>> particleTypeKey(final ParticleType<?> type) {
        return ResourceKey.create(
                ClientRegistries.PARTICLE_PROVIDER,
                Objects.requireNonNull(BuiltInRegistries.PARTICLE_TYPE.getKey(type), () -> "Unregistered particle type: " + type)
        );
    }

    private ParticleProviderHelper() {

    }
}