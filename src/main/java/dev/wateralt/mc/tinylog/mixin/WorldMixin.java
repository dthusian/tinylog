package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class WorldMixin {
  @Inject(method = "breakBlock", at = @At("HEAD"))
  public void breakBlock(BlockPos pos, boolean drop, Entity breakingEntity, int maxUpdateDepth, CallbackInfoReturnable<Boolean> cir) {
    TinyLogManager logs = Tinylog.LOGS;
    World that = (World)(Object) this;
    if(breakingEntity instanceof PlayerEntity) {
      logs.log(Util.blockEvent(
        logs,
        that,
        Ops.DESTROY_BLOCK,
        breakingEntity,
        pos,
        null,
        that.getBlockState(pos).getBlock().getName().getString()
      ));
    }
  }
}
