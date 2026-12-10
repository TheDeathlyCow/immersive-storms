package com.thedeathlycow.immersive.storms.client;

import com.thedeathlycow.immersive.storms.ImmersiveStorms;
import com.thedeathlycow.immersive.storms.client.particle.BlackWaterDropParticle;
import com.thedeathlycow.immersive.storms.client.particle.DustGrainParticle;
import com.thedeathlycow.immersive.storms.client.particle.ParticleProviderHelper;
import com.thedeathlycow.immersive.storms.registry.ISParticleTypes;
import dev.yumi.mc.core.api.ModContainer;

public class ImmersiveStormsClientBootstrap implements ClientBootstrapModInitializer {
    @Override
    public void onClientBootstrap(ModContainer modContainer) {
        ImmersiveStorms.LOGGER.info("Initializing Immersive Storms client registries");
        ParticleProviderHelper.register(ISParticleTypes.DUST_GRAIN, DustGrainParticle.Provider::new);
        ParticleProviderHelper.register(ISParticleTypes.BLACK_RAIN, BlackWaterDropParticle.Provider::new);
    }
}