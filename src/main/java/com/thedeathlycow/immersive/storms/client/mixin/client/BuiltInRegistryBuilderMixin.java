package com.thedeathlycow.immersive.storms.client.mixin.client;

import com.thedeathlycow.immersive.storms.client.ClientBootstrapModInitializer;
import com.thedeathlycow.immersive.storms.client.mixin.client.accessor.BuiltInClientRegistriesAccessor;
import dev.yumi.mc.core.api.YumiMods;
import net.minecraft.core.registries.BuiltinRegistryBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BuiltinRegistryBuilder.class)
public class BuiltInRegistryBuilderMixin {
    @Inject(method = "createContents", at = @At("RETURN"))
    private void onInitialize(CallbackInfo ci) {
        if ((Object) this == BuiltInClientRegistriesAccessor.getBuilder()) {
            YumiMods.get().invokeEntrypoints(
                    ClientBootstrapModInitializer.ENTRYPOINT_KEY,
                    ClientBootstrapModInitializer.class, ClientBootstrapModInitializer::onClientBootstrap
            );
        }
    }
}