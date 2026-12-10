package com.thedeathlycow.immersive.storms.client.mixin.client.accessor;

import net.minecraft.client.particle.ParticleResources;
import org.apache.commons.lang3.NotImplementedException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ParticleResources.MutableSpriteSet.class)
public interface MutableSpriteSetAccessor {
    @Invoker("<init>")
    static ParticleResources.MutableSpriteSet invokeInit() {
        throw new NotImplementedException();
    }
}