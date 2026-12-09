package com.smoothmc;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.ParticleStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * SmoothMC: يطبّق إعدادات فيديو خفيفة مرة واحدة فقط عند أول تشغيل.
 * لإعادة التطبيق احذف الملف: config/smoothmc.applied
 */
public class SmoothMcClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("smoothmc");

    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(SmoothMcClient::applyPreset);
    }

    private static void applyPreset(Minecraft client) {
        Path marker = FabricLoader.getInstance().getConfigDir().resolve("smoothmc.applied");
        if (Files.exists(marker)) {
            return; // طُبّق من قبل، لا نغيّر إعدادات اللاعب مرة أخرى
        }

        Options o = client.options;
        o.renderDistance().set(10);
        o.simulationDistance().set(8);
        o.entityDistanceScaling().set(0.75);
        o.particles().set(ParticleStatus.DECREASED);
        o.biomeBlendRadius().set(1);
        o.save();

        try {
            Files.writeString(marker, "applied");
        } catch (IOException e) {
            LOGGER.warn("Could not write marker file", e);
        }
        LOGGER.info("SmoothMC preset applied.");
    }
}
