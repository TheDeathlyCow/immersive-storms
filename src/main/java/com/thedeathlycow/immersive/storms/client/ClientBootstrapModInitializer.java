package com.thedeathlycow.immersive.storms.client;

import dev.yumi.mc.core.api.ModContainer;

public interface ClientBootstrapModInitializer {
    /// Represents the key which this value is defined with, whose value is {@value}.
    String ENTRYPOINT_KEY = "immersive-storms:client_bootstrap_init";

    void onClientBootstrap(ModContainer modContainer);
}