package com.thedeathlycow.immersive.storms.client.mixin.client.accessor;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.ResourceKey;
import org.apache.commons.lang3.NotImplementedException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Map;

@Mixin(ParticleResources.class)
public interface ParticleResourcesAccessor {
    @Accessor("SPRITE_SETS")
    static Map<ResourceKey<ParticleProvider<?>>, ParticleResources.MutableSpriteSet> getSpriteSets() {
        throw new NotImplementedException();
    }

    @Invoker("register")
    static <T extends ParticleOptions> void register(
            final WritableRegistry<ParticleProvider<?>> registry, final ParticleType<T> type, final ParticleProvider<T> provider
    ) {
        throw new NotImplementedException();
    }

    @Invoker("register")
    static <T extends ParticleOptions> void register(
            final WritableRegistry<ParticleProvider<?>> registry, final ParticleType<T> type, final ParticleResources.SpriteParticleRegistration<T> provider
    ) {
        throw new NotImplementedException();
    }
}
