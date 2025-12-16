package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
  @Inject(method = "damage", at = @At("HEAD"))
  public void damage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
    Entity srcEntity = source.getAttacker();
    LivingEntity that = (LivingEntity) (Object) this;
    if(srcEntity instanceof PlayerEntity) {
      TinyLogManager logs = Tinylog.LOGS;
      logs.log(Util.entityPairEvent(
        logs,
        world,
        Ops.DAMAGE_ENTITY,
        srcEntity,
        that
      ));
    }
  }
  
  @Inject(method = "onDeath", at = @At("HEAD"))
  public void onDeath(DamageSource source, CallbackInfo ci) {
    Entity srcEntity = source.getAttacker();
    LivingEntity that = (LivingEntity) (Object) this;
    if(srcEntity instanceof PlayerEntity) {
      TinyLogManager logs = Tinylog.LOGS;
      logs.log(Util.entityPairEvent(
        logs,
        that.getEntityWorld(),
        Ops.KILL_ENTITY,
        srcEntity,
        that
      ));
    }
  }
}
