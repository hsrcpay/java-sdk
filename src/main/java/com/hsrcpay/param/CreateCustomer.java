package com.hsrcpay.param;

import com.hsrcpay.Params;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

/** Parameters of {@code customers().create(...)}. */
public final class CreateCustomer extends Params {
  private CreateCustomer(Builder builder) {
    super(builder);
  }

  /**
   * Starts {@link CreateCustomer} from its required fields.
   *
   * @param name Name of the person or company.
   * @return a builder
   */
  public static Builder builder(String name) {
    return new Builder(name);
  }

  /** Builder of {@link CreateCustomer}. */
  public static final class Builder extends Params.Builder<Builder, CreateCustomer> {
    private Builder(String name) {
      set("name", required(name, "name"));
    }

    /**
     * Sets {@code account_id} (sent in the query string): account to attach the customer to.
     * Defaults to the account of the API key.
     *
     * @param accountId the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder accountId(@Nullable String accountId) {
      return setQuery("account_id", accountId);
    }

    /**
     * Sets {@code email}: email address.
     *
     * @param email the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder email(@Nullable String email) {
      return set("email", email);
    }

    /**
     * Sets {@code phone}: phone number.
     *
     * @param phone the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder phone(@Nullable String phone) {
      return set("phone", phone);
    }

    /**
     * Sets {@code country}: country code.
     *
     * @param country the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder country(@Nullable String country) {
      return set("country", country);
    }

    /**
     * Sets {@code external_reference}: your own id for this customer, unique per account among live
     * customers.
     *
     * @param externalReference the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder externalReference(@Nullable String externalReference) {
      return set("external_reference", externalReference);
    }

    /**
     * Sets {@code alternate_emails}: further email addresses.
     *
     * @param alternateEmails the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder alternateEmails(@Nullable List<String> alternateEmails) {
      return set("alternate_emails", alternateEmails);
    }

    /**
     * Sets {@code metadata}: your key-value data.
     *
     * @param metadata the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder metadata(@Nullable Map<String, Object> metadata) {
      return set("metadata", metadata);
    }

    /**
     * Sets {@code addresses}: addresses to create with the customer.
     *
     * @param addresses the value, or {@code null} to leave it unset
     * @return this builder
     */
    public Builder addresses(@Nullable List<CustomerAddressInput> addresses) {
      return set("addresses", addresses);
    }

    @Override
    public CreateCustomer build() {
      return new CreateCustomer(this);
    }
  }
}
