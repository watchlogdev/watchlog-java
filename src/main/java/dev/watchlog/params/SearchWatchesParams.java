package dev.watchlog.params;

import dev.watchlog.WatchlogParams;
import dev.watchlog.WatchlogSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code GET /search}.
 *
 * <p>Generated from the Watchlog OpenAPI document. Do not edit by hand.
 */
public final class SearchWatchesParams implements WatchlogParams {
  private final Map<String, Object> values;

  private SearchWatchesParams(Map<String, Object> values) {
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

  /** Builder for {@link SearchWatchesParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. Keywords */
    public Builder query(String value) {
      values.put("query", value);
      return this;
    }

    /** Currency of the prices: com (USD), eu (EUR), co.uk (GBP) Allowed values: com, eu, co.uk. Default: "com". */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link SearchWatchesParams}. */
    public SearchWatchesParams build() {
      if (values.get("query") == null) {
        throw new WatchlogSerializationException("The \"query\" parameter is required.", "query");
      }
      return new SearchWatchesParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
