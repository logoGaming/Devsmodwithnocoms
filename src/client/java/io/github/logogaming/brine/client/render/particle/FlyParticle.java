package io.github.logogaming.brine.client.render.particle;

import io.github.logogaming.brine.logging.BrineLogger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jetbrains.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class FlyParticle extends TextureSheetParticle {
    private static final RandomSource RANDOM =  RandomSource.create();

    protected FlyParticle(ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, SpriteSet sprites) {
        super(level, x, y, z, xSpeed, ySpeed, zSpeed);
        this.setSpriteFromAge(sprites);
        this.lifetime = 140;
        this.friction = 0.99F;
        this.alpha = 0.0F;
        this.scale(0.05F);
    }

    @Override
    public void tick() {
        super.tick();
        if (RANDOM.nextFloat() < 0.2F) {
            this.xd *= random.nextFloat() * 4 - 2;
            this.yd *= random.nextFloat() * 4 - 2;
            this.zd *= random.nextFloat() * 4 - 2;
        }
        this.alpha = this.calculateAlpha(this.age);
    }

    private float calculateAlpha(int age) {
        float a = Math.abs(age - 70);
        if (a <= 50) {
            return 1.0F;
        }
        return (20 - (a - 50)) / 20;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Environment(EnvType.CLIENT)
    public static class FlyOnPoopProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprite;

        public FlyOnPoopProvider(SpriteSet sprites) {
            this.sprite = sprites;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType type, ClientLevel level, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new FlyParticle(level, x, y, z, xSpeed, ySpeed, zSpeed, this.sprite);
        }
    }
}
