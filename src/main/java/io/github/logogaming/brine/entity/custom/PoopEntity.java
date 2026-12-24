package io.github.logogaming.brine.entity.custom;

import io.github.logogaming.brine.BrineParticleTypes;
import io.github.logogaming.brine.entity.ModEntityTypes;
import io.github.logogaming.brine.item.BrineItems;
import io.github.logogaming.brine.sound.BrineSoundEvents;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class PoopEntity extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(PoopEntity.class, EntityDataSerializers.FLOAT);
    public LivingEntity owner;

    public PoopEntity(EntityType<? extends ThrowableItemProjectile> entityType, Level level) {
        super(entityType, level);
    }

    public PoopEntity(Level level, LivingEntity shooter) {
        super(ModEntityTypes.POOP, shooter, level);
        this.entityData.set(SIZE, shooter.getEyeHeight());
    }

    public PoopEntity(Level level, double x, double y, double z) {
        super(ModEntityTypes.POOP, x, y, z, level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SIZE, 1F);
    }

    public float getSize() {
        return this.entityData.get(SIZE);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.onGround()) {

            if (this.random.nextInt(69) == 0) {
                double x = this.getX() + this.random.nextFloat() - 0.5F;
                double y = this.getY() + this.random.nextFloat() / 2;
                double z = this.getZ() + this.random.nextFloat() - 0.5F;
                level().addParticle(
                        BrineParticleTypes.FLY_ON_POOP,
                        x, y, z, 0, 0, 0
                );
            }
            if (this.random.nextInt(69) < 10) {
                level().addParticle(
                        BrineParticleTypes.POOP_SMELL,
                        this.getX() + (this.random.nextFloat() - 0.5F),
                        this.getY() + this.random.nextFloat() * 0.4F,
                        this.getZ() + (this.random.nextFloat() - 0.5F),
                        0, 0, 0
                );
                this.playSound(BrineSoundEvents.FLY);
            }
        }
    }

    @Override
    protected Item getDefaultItem() {
        return BrineItems.POOP;
    }


    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
    }


    @Override
    protected void onHitBlock(BlockHitResult result) {
        this.setOnGround(true);
        this.setDeltaMovement(Vec3.ZERO);
        super.onHitBlock(result);
    }
}
