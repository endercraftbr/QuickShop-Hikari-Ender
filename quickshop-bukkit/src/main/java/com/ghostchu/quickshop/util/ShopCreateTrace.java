package com.ghostchu.quickshop.util;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Shop creation diagnostics via a dedicated JUL logger that bypasses the plugin logger's
 * Rollbar filter (which can suppress SEVERE records that carry a throwable).
 */
public final class ShopCreateTrace {

  private static final String TAG = "[ShopCreate] ";
  private static final Logger LOG = Logger.getLogger("QuickShop-Hikari/ShopCreate");

  private ShopCreateTrace() {
  }

  public static void bootMarker(@NotNull final String version) {

    info("Diagnostic trace active (version=" + version + ")");
  }

  public static void info(@NotNull final String message) {

    LOG.log(Level.INFO, TAG + message);
  }

  public static void warn(@NotNull final String message) {

    LOG.log(Level.WARNING, TAG + message);
  }

  public static void fail(@NotNull final String message, @Nullable final Throwable error) {

    if(error == null) {
      LOG.log(Level.SEVERE, TAG + message);
      return;
    }
    LOG.log(Level.SEVERE, TAG + message, error);
  }
}
