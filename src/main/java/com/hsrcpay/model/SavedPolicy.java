package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;
import org.jspecify.annotations.Nullable;

/**
 * The result of {@code routingPolicy().save(...)}.
 *
 * @param policy The new active version.
 * @param warnings Findings that did not block the save.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SavedPolicy(
    @JsonProperty(value = "policy", required = true) Policy policy,
    @JsonProperty("warnings") List<PolicyIssue> warnings) {

  /** Copies collections so the record stays immutable. */
  public SavedPolicy {
    warnings = Models.list(warnings);
  }

  /**
   * Starts a {@link SavedPolicy}.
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
    builder.policy = policy;
    builder.warnings = warnings;
    return builder;
  }

  /** Builder of {@link SavedPolicy}. */
  public static final class Builder {
    private @Nullable Policy policy;
    private @Nullable List<PolicyIssue> warnings;

    private Builder() {}

    /**
     * Sets {@code policy}: the new active version.
     *
     * @param policy the value
     * @return this builder
     */
    public Builder policy(@Nullable Policy policy) {
      this.policy = policy;
      return this;
    }

    /**
     * Sets {@code warnings}: findings that did not block the save.
     *
     * @param warnings the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder warnings(@Nullable List<PolicyIssue> warnings) {
      this.warnings = warnings;
      return this;
    }

    /**
     * Builds the {@link SavedPolicy}.
     *
     * @return a new {@link SavedPolicy}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public SavedPolicy build() {
      return new SavedPolicy(Models.required(policy, "policy"), warnings);
    }
  }
}
