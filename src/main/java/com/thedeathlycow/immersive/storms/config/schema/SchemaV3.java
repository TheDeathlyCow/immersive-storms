package com.thedeathlycow.immersive.storms.config.schema;

import com.thedeathlycow.immersive.storms.ImmersiveStorms;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class SchemaV3 {
    public static void run(int originalSchemaVersion) throws IOException {
        Path oldBiomes = ImmersiveStorms.getConfigDir().resolve("biomes.json5");

        if (Files.exists(oldBiomes)) {
            Files.delete(oldBiomes);
        }
    }

    private SchemaV3() {

    }
}