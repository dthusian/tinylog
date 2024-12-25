package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class BlockItemMixin {
  @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"))
  public void place(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> cir) {
    TinyLogManager logs = Tinylog.LOGS;
    PlayerEntity pl = context.getPlayer();
    if(pl == null) return;
    BlockPos pos = context.getBlockPos();

    logs.log(Util.blockEvent(
      logs,
      context.getWorld(),
      Ops.PLACE_BLOCK,
      pl,
      pos,
      context.getStack().getItem().getName().getString(),
      null
    ));
  }
}
