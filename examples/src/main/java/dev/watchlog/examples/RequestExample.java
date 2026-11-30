package dev.watchlog.examples;

import dev.watchlog.ApiResponse;
import dev.watchlog.WatchlogApiException;
import dev.watchlog.WatchlogClient;
import java.util.Map;

/** Run with WATCHLOG_API_KEY set. */
public final class RequestExample {
  private RequestExample() {}

  public static void main(String[] args) throws Exception {
    WatchlogClient client = WatchlogClient.fromEnv();
    try {
      ApiResponse response = client.request("GET", "/account", Map.of());
      System.out.println(response.text());
    } catch (WatchlogApiException e) {
      System.err.println("HTTP " + e.status() + ": " + e.getMessage());
    }
  }
}
