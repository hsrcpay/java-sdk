package com.hsrcpay.param;

import com.hsrcpay.Params;
import com.hsrcpay.model.MethodKind;
import org.jspecify.annotations.Nullable;

/** Filters of {@code paymentProviders().list(...)}. */
public final class ListPaymentProviders extends Params {
  private ListPaymentProviders(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link ListPaymentProviders} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link ListPaymentProviders}
   */
  public static ListPaymentProviders empty() {
    return builder().build();
  }

  /** Builder of {@link ListPaymentProviders}. */
  public static final class Builder extends Params.Builder<Builder, ListPaymentProviders> {
    private Builder() {}

    /**
     * Sets {@code sandbox_mode} (sent in the query string): {@code true} lists sandbox providers
     * only, {@code false} production only. Not together with {@code account_id}.
     *
     * @param sandboxMode the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder sandboxMode(@Nullable Boolean sandboxMode) {
      return setQuery("sandbox_mode", sandboxMode);
    }

    /**
     * Sets {@code account_id}: lists the providers of this account's mode (a test account is
     * sandbox). Not together with {@code sandbox_mode}. With neither, every environment is listed.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return set("account_id", accountId);
    }

    /**
     * Sets {@code query}: matches identifier, name, family and method keys.
     *
     * @param query the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder query(@Nullable String query) {
      return set("query", query);
    }

    /**
     * Sets {@code method_kind}: only providers that support this method kind.
     *
     * @param methodKind the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKind(@Nullable MethodKind methodKind) {
      return set("method_kind", methodKind);
    }

    /**
     * Sets {@code method_key}: only providers that support this method key, for example {@code
     * card:visa}.
     *
     * @param methodKey the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder methodKey(@Nullable String methodKey) {
      return set("method_key", methodKey);
    }

    /**
     * Sets {@code country}: only providers that serve this country or every country.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      return set("country", country);
    }

    /**
     * Sets {@code page}: page number, starting at 1.
     *
     * @param page the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder page(@Nullable Integer page) {
      return set("page", page);
    }

    /**
     * Sets {@code limit}: page size.
     *
     * @param limit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder limit(@Nullable Integer limit) {
      return set("limit", limit);
    }

    @Override
    public ListPaymentProviders build() {
      return new ListPaymentProviders(this);
    }
  }
}
