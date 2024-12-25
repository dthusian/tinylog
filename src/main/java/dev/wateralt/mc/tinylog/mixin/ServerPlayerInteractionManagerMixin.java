package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.Ops;
import dev.wateralt.mc.tinylog.TinyLogManager;
import dev.wateralt.mc.tinylog.Tinylog;
import dev.wateralt.mc.tinylog.Util;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerInteractionManager.class)
public class ServerPlayerInteractionManagerMixin {
  @Shadow protected ServerWorld world;

  @Shadow @Final protected ServerPlayerEntity player;

  @Inject(method = "interactBlock", at = @At("RETURN"))
  public void interactBlock(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, BlockHitResult hitResult, CallbackInfoReturnable<ActionResult> cir) {
    if(cir.getReturnValue().equals(ActionResult.SUCCESS) || cir.getReturnValue().equals(ActionResult.SUCCESS_SERVER)) {
      TinyLogManager logs = Tinylog.LOGS;
      logs.log(Util.blockEvent(
        logs,
        world,
        Ops.INTERACT_BLOCK,
        player,
        hitResult.getBlockPos(),
        stack.getItem().getName().getString(),
        world.getBlockState(hitResult.getBlockPos()).getBlock().getName().getString()
      ));
    }
  }
  
  @Inject(method = "tryBreakBlock", at = @At("RETURN"))
  public void tryBreakBlock(BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
    TinyLogManager logs = Tinylog.LOGS;
    logs.log(Util.blockEvent(
      logs,
      world,
      Ops.DESTROY_BLOCK,
      player,
      pos,
      null,
      world.getBlockState(pos).getBlock().getName().getString()
    ));
  }
}
