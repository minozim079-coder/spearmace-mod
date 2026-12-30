package com.example.spearmace.entity;

import com.example.spearmace.SpearMaceMod;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class WindChargeEntity extends ThrownItemEntity {
    public WindChargeEntity(EntityType<? extends WindChargeEntity> entityType, World world) {
        super(entityType, world);
    }

    public WindChargeEntity(World world, LivingEntity owner) {
        super(SpearMaceMod.WIND_CHARGE_ENTITY, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return SpearMaceMod.WIND_CHARGE;
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.world.isClient) {
            Vec3d pos = hitResult.getPos();
            double radius = 3.2;
            Box box = new Box(pos.x - radius, pos.y - radius, pos.z - radius,
                              pos.x + radius, pos.y + radius, pos.z + radius);

            List<Entity> entities = this.world.getOtherEntities(this, box);
            for (Entity entity : entities) {
                double dx = entity.getX() - pos.x;
                double dy = entity.getY() + 0.5 - pos.y;
                double dz = entity.getZ() - pos.z;
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist < radius && dist > 0.01) {
                    double strength = (1.0 - dist / radius) * 1.35;
                    entity.addVelocity((dx / dist) * strength, Math.max(0.55, (dy / dist) * strength + 0.65), (dz / dist) * strength);
                    entity.velocityModified = true;
                    entity.fallDistance = 0.0F; // إلغاء ضرر السقوط عند القفز بالريح
                }
            }

            this.world.playSound(null, pos.x, pos.y, pos.z,
                    SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.7F, 1.8F);

            if (this.world instanceof ServerWorld) {
                ((ServerWorld) this.world).spawnParticles(ParticleTypes.CLOUD, pos.x, pos.y, pos.z, 18, 0.5, 0.5, 0.5, 0.15);
            }
            this.remove();
        }
    }
}
