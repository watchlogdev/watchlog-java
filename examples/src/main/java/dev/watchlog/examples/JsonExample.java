package dev.watchlog.examples;

import dev.watchlog.ApiResponse;
import dev.watchlog.WatchlogClient;
import dev.watchlog.params.SearchWatchesParams;

/** Run with WATCHLOG_API_KEY set. */
public final class JsonExample {
  private JsonExample() {}

  public static void main(String[] args) throws Exception {
    WatchlogClient client = WatchlogClient.fromEnv();
    ApiResponse response = client.searchWatches(SearchWatchesParams.builder().query("submariner").build());
    System.out.println(response.json().toPrettyString());
  }
}
