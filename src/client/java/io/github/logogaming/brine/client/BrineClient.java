package io.github.logogaming.brine.client;

import io.github.logogaming.brine.client.render.particle.FlyParticle;
import io.github.logogaming.brine.client.hud.BrineHud;
import io.github.logogaming.brine.client.render.BrineRenderTypes;
import io.github.logogaming.brine.client.render.entity.clam.ClamRenderer;
import io.github.logogaming.brine.client.render.entity.ModEntityModelLayers;
import io.github.logogaming.brine.client.render.entity.poop.PoopRenderer;
import io.github.logogaming.brine.client.render.item.BrineModelPredicates;
import io.github.logogaming.brine.BrineParticleTypes;
import io.github.logogaming.brine.client.render.particle.PoopSmellParticle;
import io.github.logogaming.brine.client.shader.BrineShaders;
import io.github.logogaming.brine.entity.ModEntityTypes;
import io.github.logogaming.brine.logging.BrineLogger;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

import static io.github.logogaming.brine.BrineParticleTypes.FLY_ON_POOP;
import static io.github.logogaming.brine.BrineParticleTypes.POOP_SMELL;

public class BrineClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BrineConfig.load();
        BrineCommands.register();
        BrineModelPredicates.registerModelPredicates();
        BrineShaders.register();
        BrineRenderTypes.registerShaders();
        BrineHud.register();
        BrineWaterRender.register();
        BrineParticleTypes.registerParticles();
        WaterSplash.register();
        ModEntityModelLayers.registerModelLayers();

        ParticleFactoryRegistry.getInstance().register(FLY_ON_POOP, FlyParticle.FlyOnPoopProvider::new);
        ParticleFactoryRegistry.getInstance().register(POOP_SMELL, PoopSmellParticle.PoopSmellProvider::new);

        EntityRendererRegistry.register(ModEntityTypes.CLAM, ClamRenderer::new);
        EntityRendererRegistry.register(ModEntityTypes.POOP, PoopRenderer::new);
        BrineProperties.initialize();
        BrineLogger.info("Client Loading..");
    }
}
