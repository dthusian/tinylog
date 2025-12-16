package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.Ops;
import dev.wateralt.mc.tinylog.TinyLogManager;
import dev.wateralt.mc.tinylog.Tinylog;
import dev.wateralt.mc.tinylog.Util;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.entity.ContainerUser;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChestBlockEntity.class)
public class ChestBlockEntityMixin {
  @Inject(method = "onOpen", at = @At("HEAD"))
  public void onOpen(ContainerUser user, CallbackInfo ci) {
    TinyLogManager logs = Tinylog.LOGS;
    ChestBlockEntity that = (ChestBlockEntity) (Object) this;
    if(user instanceof PlayerEntity player) {
      logs.log(Util.chestEvent(
        logs,
        player.getEntityWorld(),
        Ops.INV_OPEN,
        player,
        that.getPos(),
        that
      ));
    }
  }
  
  @Inject(method = "onClose", at = @At("HEAD"))
  public void onClose(ContainerUser user, CallbackInfo ci) {
    TinyLogManager logs = Tinylog.LOGS;
    ChestBlockEntity that = (ChestBlockEntity) (Object) this;
    if(user instanceof PlayerEntity player) {
      logs.log(Util.chestEvent(
        logs,
        player.getEntityWorld(),
        Ops.INV_CLOSE,
        player,
        that.getPos(),
        that
      ));
    }
  }
}
