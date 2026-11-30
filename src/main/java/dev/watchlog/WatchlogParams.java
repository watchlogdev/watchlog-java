package dev.watchlog;

import java.util.Map;

/** Parameters of one endpoint, in wire order. Implemented by every class in {@code dev.watchlog.params}. */
public interface WatchlogParams {
  /** Wire name to value; null values are omitted from requests. */
  Map<String, Object> toMap();
}
