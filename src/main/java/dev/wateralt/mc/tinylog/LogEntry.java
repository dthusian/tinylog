package dev.wateralt.mc.tinylog;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public record LogEntry(
  // Timestamp
  String ts,
  // World
  String world,
  // Operation
  int op,
  // Source entity
  String se,
  // Destination entity
  String de,
  // Source position
  double[] sp,
  // Destination position
  double[] dp,
  // Item/block
  String item,
  String block,
  String extra
) {
  private static String datos(double[] a) {
    if(a == null) {
      return "null";
    } else {
      StringBuilder s = new StringBuilder();
      for(int i = 0; i < a.length; i++) {
        if(i > 0) {
          s.append(",");
        }
        s.append(a[i]);
      }
      return s.toString();
    }
  }
  public String toString() {
    return "[%s] %d src:%s@%s dst:%s@%s item:%s".formatted(ts, op, se, datos(sp), de, datos(dp), item);
  }
}
