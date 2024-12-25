package dev.wateralt.mc.tinylog;

import com.fasterxml.jackson.databind.util.ISO8601DateFormat;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import com.google.gson.Gson;
import net.minecraft.util.math.Vec3d;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.Date;
import java.util.TimeZone;

public class TinyLogManager {
  private final DateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
  private final DateFormat DAY_ONLY_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
  private static final String PATH_BASE = "tinylog/";
  private static final String PATH_SUFFIX = ".tlog";
  private Writer logFile;
  private String lastLogDay;
  private final Gson gson;
  
  public TinyLogManager() {
    new File(PATH_BASE).mkdirs();
    DATE_FORMAT.setTimeZone(TimeZone.getTimeZone("UTC"));
    DAY_ONLY_FORMAT.setTimeZone(TimeZone.getTimeZone("UTC"));
    gson = new Gson();
    lastLogDay = "";
    reopenFile();
  }
  
  private void reopenFile() {
    String today = DAY_ONLY_FORMAT.format(new Date());
    if(!today.equals(lastLogDay)) {
      if(logFile != null) {
        try {
          logFile.flush();
          logFile.close();
        } catch(IOException err) {
          System.out.println("TinyLog: failed to close log. womp womp.");
        }
      }
      lastLogDay = today;
      try {
        String filename = PATH_BASE + lastLogDay + PATH_SUFFIX;
        logFile = new FileWriter(filename, true);
        System.out.println("TinyLog: opened " + filename);
      } catch(IOException err) {
        System.out.println("TinyLog: failed to open new logfile. re-throwing exception.");
        throw new RuntimeException(err);
      }
    }
  }
  
  public void log(LogEntry entry) {
    reopenFile();
    try {
      logFile.write(gson.toJson(entry));
      logFile.write('\n');
      logFile.flush();
    } catch(IOException err) {
      System.out.println("TinyLog: failed to write log");
    }
  }

  public String now() {
    return DATE_FORMAT.format(new Date());
  }
  
  public void close() {
    try {
      logFile.close();
    } catch(IOException err) {}
  }
}
