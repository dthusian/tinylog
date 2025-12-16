package dev.wateralt.mc.tinylog;

import net.minecraft.entity.Entity;
import net.minecraft.inventory.Inventory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Util {
  public static double[] v3toda(Vec3d v) {
    return new double[] { v.getX(), v.getY(), v.getZ() };
  }
  
  public static LogEntry blockEvent(TinyLogManager logs, World world, int op, Entity player, BlockPos blockPos, String item, String block) {
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      player.getName().getString(),
      null,
      v3toda(player.getSyncedPos()),
      new double[] { blockPos.getX(), blockPos.getY(), blockPos.getZ() },
      item,
      block,
      null
    );
  }

  public static LogEntry entityEvent(TinyLogManager logs, World world, int op, Entity src, Vec3d dstPos) {
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      src.getName().getString(),
      null,
      v3toda(src.getSyncedPos()),
      v3toda(dstPos != null ? dstPos : src.getSyncedPos()),
      null,
      null,
      null
    );
  }
  
  public static LogEntry entityPairEvent(TinyLogManager logs, World world, int op, Entity src, Entity dst) {
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      src.getName().getString(),
      dst.getName().getString(),
      v3toda(src.getSyncedPos()),
      v3toda(dst.getSyncedPos()),
      null,
      null,
      null
    );
  }
  
  public static LogEntry chestEvent(TinyLogManager logs, World world, int op, Entity src, BlockPos pos, Inventory inv) {
    StringBuilder invData = new StringBuilder();
    for(int i = 0; i < inv.size(); i++) {
      invData.append(inv.getStack(i).getCount());
      invData.append(' ');
      invData.append(inv.getStack(i).getName().getString());
      invData.append(',');
    }
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      src.getName().getString(),
      null,
      v3toda(src.getSyncedPos()),
      new double[] { pos.getX(), pos.getY(), pos.getZ() },
      null,
      null,
      invData.toString()
    );
  }
}
