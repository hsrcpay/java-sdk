package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * Volume, refunds and disputes per currency over a range of UTC days.
 *
 * @param start First day of the range, {@code YYYY-MM-DD} UTC.
 * @param end Last day of the range, included, {@code YYYY-MM-DD} UTC.
 * @param currencies One summary per currency.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PaymentsSummary(
    @JsonProperty(value = "start", required = true) String start,
    @JsonProperty(value = "end", required = true) String end,
    @JsonProperty("currencies") List<ReportCurrencySummary> currencies) {

  /** Copies collections so the record stays immutable. */
  public PaymentsSummary {
    currencies = Models.list(currencies);
  }

  /**
   * Starts a {@link PaymentsSummary}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.start = start;
    builder.end = end;
    builder.currencies = currencies;
    return builder;
  }

  /** Builder of {@link PaymentsSummary}. */
  public static final class Builder {
    private @Nullable String start;
    private @Nullable String end;
    private @Nullable List<ReportCurrencySummary> currencies;

    private Builder() {}

    /**
     * Sets {@code start}: first day of the range, {@code YYYY-MM-DD} UTC.
     *
     * @param start the value
     * @return this builder
     */
    public Builder start(@Nullable String start) {
      this.start = start;
      return this;
    }

    /**
     * Sets {@code end}: last day of the range, included, {@code YYYY-MM-DD} UTC.
     *
     * @param end the value
     * @return this builder
     */
    public Builder end(@Nullable String end) {
      this.end = end;
      return this;
    }

    /**
     * Sets {@code currencies}: one summary per currency.
     *
     * @param currencies the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currencies(@Nullable List<ReportCurrencySummary> currencies) {
      this.currencies = currencies;
      return this;
    }

    /**
     * Builds the {@link PaymentsSummary}.
     *
     * @return a new {@link PaymentsSummary}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public PaymentsSummary build() {
      return new PaymentsSummary(
          Models.required(start, "start"), Models.required(end, "end"), currencies);
    }
  }
}
