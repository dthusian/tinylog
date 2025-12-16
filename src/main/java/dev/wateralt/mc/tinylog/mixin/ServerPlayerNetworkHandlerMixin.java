package dev.wateralt.mc.tinylog.mixin;

import dev.wateralt.mc.tinylog.LogEntry;
import dev.wateralt.mc.tinylog.Ops;
import dev.wateralt.mc.tinylog.Tinylog;
import dev.wateralt.mc.tinylog.Util;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ConnectedClientData;
import net.minecraft.server.network.ServerPlayNetworkHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayNetworkHandler.class)
public class ServerPlayerNetworkHandlerMixin {
  @Shadow public ServerPlayerEntity player;

  @Inject(method = "<init>", at = @At("TAIL"))
  void init(MinecraftServer server, ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData, CallbackInfo ci) {
    Tinylog.LOGS.log(Util.entityEvent(Tinylog.LOGS, player.getEntityWorld(), Ops.PLAYER_JOIN, player, null));
  }

  @Inject(method = "onDisconnected", at = @At("TAIL"))
  void onDisconnected(DisconnectionInfo info, CallbackInfo ci) {
    Tinylog.LOGS.log(Util.entityEvent(Tinylog.LOGS, player.getEntityWorld(), Ops.PLAYER_LEAVE, player, null));
  }
}
