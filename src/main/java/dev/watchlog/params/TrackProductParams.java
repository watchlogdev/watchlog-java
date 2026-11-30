package dev.watchlog.params;

import dev.watchlog.WatchlogParams;
import dev.watchlog.WatchlogSerializationException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Parameters for {@code POST /products}.
 *
 * <p>Generated from the Watchlog OpenAPI document. Do not edit by hand.
 */
public final class TrackProductParams implements WatchlogParams {
  private final Map<String, Object> values;

  private TrackProductParams(Map<String, Object> values) {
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

  /** Builder for {@link TrackProductParams}. */
  public static final class Builder {
    private final Map<String, Object> values = new LinkedHashMap<>();

    private Builder() {}

    /** Required. Reference number (126610LN), with its filters if any (126610LN:used:europe), listing id (id49860660) or listing link */
    public Builder product(String value) {
      values.put("product", value);
      return this;
    }

    /** Currency of the prices: com (USD), eu (EUR), co.uk (GBP) Allowed values: com, eu, co.uk. Default: "com". */
    public Builder marketplace(String value) {
      values.put("marketplace", value);
      return this;
    }

    /** Email the owner when the price goes at or below this amount (on the free plan, for the first 5 products with an alert). null removes it. */
    public Builder targetPrice(Number value) {
      values.put("target_price", value);
      return this;
    }

    /** Minutes between two checks (1440 = daily). Checks faster than daily need a plan or a credit pack: every 60 minutes with a pack or Starter, 30 with Pro, 5 with Business. Default: 1440. */
    public Builder intervalMinutes(Long value) {
      values.put("interval_minutes", value);
      return this;
    }

    /** Answer once the first check is done (up to 45 seconds) Default: false. */
    public Builder wait(Boolean value) {
      values.put("wait", value);
      return this;
    }

    /** Validates required parameters and returns the immutable {@link TrackProductParams}. */
    public TrackProductParams build() {
      if (values.get("product") == null) {
        throw new WatchlogSerializationException("The \"product\" parameter is required.", "product");
      }
      return new TrackProductParams(java.util.Collections.unmodifiableMap(new LinkedHashMap<>(values)));
    }
  }
}
