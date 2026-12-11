package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code disputes().update(...)}. */
public final class UpdateDispute extends Params {
  private UpdateDispute(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link UpdateDispute} with every field unset.
   *
   * @return a builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Parameters with every field unset.
   *
   * @return empty {@link UpdateDispute}
   */
  public static UpdateDispute empty() {
    return builder().build();
  }

  /** Builder of {@link UpdateDispute}. */
  public static final class Builder extends Params.Builder<Builder, UpdateDispute> {
    private Builder() {}

    /**
     * Sets {@code account_id} (sent in the query string): account of the dispute. Defaults to the
     * account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code evidence}: evidence to save. Fields merge with the saved ones; an empty string
     * clears one.
     *
     * @param evidence the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder evidence(@Nullable DisputeEvidenceInput evidence) {
      return set("evidence", evidence);
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, String> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code submit}: sends the evidence to the issuer. The dispute moves to {@code
     * under_review} and the evidence locks.
     *
     * @param submit the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder submit(@Nullable Boolean submit) {
      return set("submit", submit);
    }

    @Override
    public UpdateDispute build() {
      return new UpdateDispute(this);
    }
  }
}
