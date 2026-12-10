package com.thedeathlycow.immersive.storms.client.mixin.client.accessor;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.registries.BuiltinRegistryBuilder;
import org.apache.commons.lang3.NotImplementedException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BuiltInClientRegistries.class)
public interface BuiltInClientRegistriesAccessor {
    @Accessor("BUILDER")
    static BuiltinRegistryBuilder getBuilder() {
        throw new NotImplementedException();
    }
}