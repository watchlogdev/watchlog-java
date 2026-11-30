package dev.watchlog.params;

import dev.watchlog.WatchlogParams;
import dev.watchlog.WatchlogSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /history}.
 *
 * <p>Generated from the Watchlog OpenAPI document. Do not edit by hand.
 */
public final class GetWatchHistoryParams implements WatchlogParams {
  private final Map<String, Object> values;

  private GetWatchHistoryParams(Map<String, Object> values) {
    this.values = values;
  }

  /** Returns a new builder. */
  public static Builder builder() {
    return new Builder();
  }

  @Override
  public Map<String, Object> toMap() {
    return values;
  }

  /** Builder for {@link GetWatchHistoryParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. watch reference number (126610LN), optionally narrowed to a condition and sellers' region (126610LN:used:europe), or listing id (id49860660) */
    public Builder watchId(String value) {
      values.put("watch_id", value);
      return this;
    }

    /** Currency of the prices: com (USD), eu (EUR), co.uk (GBP) Allowed values: com, eu, co.uk. Default: "com". */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** History period in days. The free plan reads the last 30: history_days says which period was returned. Default: 90. */
    public Builder days(Long value) {
      values.put("days", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link GetWatchHistoryParams}. */
    public GetWatchHistoryParams build() {
      if (values.get("watch_id") == null) {
        throw new WatchlogSerializationException("The \"watch_id\" parameter is required.", "watch_id");
      }
      return new GetWatchHistoryParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
