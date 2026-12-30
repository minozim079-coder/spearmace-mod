package com.example.spearmace.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class SpearMaceItem extends SwordItem {
    private static final float MIN_FALL_DISTANCE = 1.5F;
    private static final float DAMAGE_PER_BLOCK = 2.5F;
    private static final float MAX_BONUS_DAMAGE = 24.0F;

    public SpearMaceItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    // كليك يمين: اندفاع الرمح (Spear Lunge)
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!user.getItemCooldownManager().isCoolingDown(this)) {
            Vec3d look = user.getRotationVector().normalize();
            user.addVelocity(look.x * 1.15, Math.max(0.25, look.y * 0.65), look.z * 1.15);
            user.velocityModified = true;
            user.getItemCooldownManager().set(this, 35);

            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ITEM_TRIDENT_RIPTIDE_1, SoundCategory.PLAYERS, 0.8F, 1.3F);

            return TypedActionResult.success(stack, world.isClient());
        }
        return TypedActionResult.pass(stack);
    }

    // ضرب أثناء السقوط: سحقة الصولجان (Mace Smash)
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.postHit(stack, target, attacker);

        if (!attacker.world.isClient && attacker instanceof PlayerEntity) {
            PlayerEntity player = (PlayerEntity) attacker;
            float fall = player.fallDistance;
            boolean isPlunging = fall > MIN_FALL_DISTANCE
                    && !player.isOnGround()
                    && !player.isClimbing()
                    && !player.isFallFlying();

            if (isPlunging) {
                float bonus = Math.min(fall * DAMAGE_PER_BLOCK, MAX_BONUS_DAMAGE);
                target.damage(DamageSource.player(player), bonus);

                // دفع الهدف لأعلى قليلاً وارتداد اللاعب
                target.addVelocity(0.0, 0.45, 0.0);
                target.velocityModified = true;

                player.setVelocity(player.getVelocity().x, 0.42, player.getVelocity().z);
                player.velocityModified = true;
                player.fallDistance = 0.0F;

                player.world.playSound(null, target.getBlockPos(),
                        SoundEvents.ENTITY_GENERIC_EXPLODE, SoundCategory.PLAYERS, 0.9F, 0.9F);

                if (player.world instanceof ServerWorld) {
                    ServerWorld serverWorld = (ServerWorld) player.world;
                    serverWorld.spawnParticles(ParticleTypes.EXPLOSION, target.getX(), target.getY() + 0.5, target.getZ(), 2, 0.2, 0.2, 0.2, 0.0);
                    serverWorld.spawnParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1.0, target.getZ(), 18, 0.4, 0.3, 0.4, 0.1);
                }
            }
        }
        return result;
    }
}
