package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.Currency;
import com.hsrcpay.model.ReportType;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code reports().export(...)}. */
public final class ExportReport extends Params {
  private ExportReport(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ExportReport} from its required fields.
   *
   * @param type The dataset to export.
   * @return a builder
   */
  public static Builder builder(ReportType type) {
    return new Builder(type);
  }

  /** Builder of {@link ExportReport}. */
  public static final class Builder extends Params.Builder<Builder, ExportReport> {
    private Builder(ReportType type) {
      set("type", required(type, "type"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to read. Defaults to the account
     * of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code from}: first UTC day, {@code YYYY-MM-DD}. Defaults to 30 days ending on {@code
     * to}.
     *
     * @param from the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder from(@Nullable String from) {
      return set("from", from);
    }

    /**
     * Sets {@code to}: last UTC day, included, {@code YYYY-MM-DD}. Defaults to today.
     *
     * @param to the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder to(@Nullable String to) {
      return set("to", to);
    }

    /**
     * Sets {@code currency}: only this currency.
     *
     * @param currency the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder currency(@Nullable Currency currency) {
      return set("currency", currency);
    }

    @Override
    public ExportReport build() {
      return new ExportReport(this);
    }
  }
}
