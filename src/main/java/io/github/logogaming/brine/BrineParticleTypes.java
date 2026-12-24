package io.github.logogaming.brine;

//import io.github.logogaming.brine.client.render.particle.FlyParticle;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class BrineParticleTypes {
    public static final SimpleParticleType FLY_ON_POOP = FabricParticleTypes.simple();
    public static final SimpleParticleType POOP_SMELL = FabricParticleTypes.simple();

    public static void registerParticles() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Brine.id("fly_particle"), FLY_ON_POOP);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Brine.id("poop_smell"), POOP_SMELL);

    }
}
