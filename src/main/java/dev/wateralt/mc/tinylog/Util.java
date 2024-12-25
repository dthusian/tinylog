package dev.wateralt.mc.tinylog;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class Util {
  public static LogEntry blockEvent(TinyLogManager logs, World world, int op, Entity player, BlockPos blockPos, String item, String block) {
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      player.getName().getString(),
      null,
      new double[] { player.getX(), player.getY(), player.getZ() },
      new double[] { blockPos.getX(), blockPos.getY(), blockPos.getZ() },
      item,
      block
    );
  }

  public static LogEntry entityEvent(TinyLogManager logs, World world, int op, Entity src, Entity dst) {
    return new LogEntry(
      logs.now(),
      world.getDimensionEntry().getIdAsString(),
      op,
      src.getName().getString(),
      dst.getName().getString(),
      new double[] { src.getX(), src.getY(), src.getZ() },
      new double[] { dst.getX(), dst.getY(), dst.getZ() },
      null,
      null
    );
  }
}
