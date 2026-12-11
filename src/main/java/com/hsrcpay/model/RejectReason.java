package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.hsrcpay.ApiEnum;
import java.util.List;

/** Why a config was left out of a plan. */
public final class RejectReason extends ApiEnum {
  /** The provider is disabled. */
  public static final RejectReason PROVIDER_DISABLED = new RejectReason("provider_disabled");

  /** The provider is in maintenance. */
  public static final RejectReason PROVIDER_MAINTENANCE = new RejectReason("provider_maintenance");

  /** The method is restricted. */
  public static final RejectReason METHOD_RESTRICTED = new RejectReason("method_restricted");

  /** The method is not available in the account's country. */
  public static final RejectReason METHOD_NOT_AVAILABLE_IN_ACCOUNT_COUNTRY =
      new RejectReason("method_not_available_in_account_country");

  /** The provider is not available in the account's country. */
  public static final RejectReason PROVIDER_NOT_AVAILABLE_IN_ACCOUNT_COUNTRY =
      new RejectReason("provider_not_available_in_account_country");

  /** The config is disabled. */
  public static final RejectReason CONFIG_DISABLED = new RejectReason("config_disabled");

  /** The config does not match the provider definition. */
  public static final RejectReason CONFIG_INVALID_AGAINST_DEFINITION =
      new RejectReason("config_invalid_against_definition");

  /** The method kind was not requested. */
  public static final RejectReason METHOD_KIND_NOT_REQUESTED =
      new RejectReason("method_kind_not_requested");

  /** The provider does not support the method. */
  public static final RejectReason METHOD_NOT_SUPPORTED = new RejectReason("method_not_supported");

  /** The config does not allow the method. */
  public static final RejectReason METHOD_NOT_ALLOWED = new RejectReason("method_not_allowed");

  /** No network of the card is accepted. */
  public static final RejectReason NO_ACCEPTANCE_NETWORK =
      new RejectReason("no_acceptance_network");

  /** The currency is not supported. */
  public static final RejectReason CURRENCY_NOT_SUPPORTED =
      new RejectReason("currency_not_supported");

  /** The customer country is not supported. */
  public static final RejectReason CUSTOMER_COUNTRY_NOT_SUPPORTED =
      new RejectReason("customer_country_not_supported");

  /** The amount is out of range. */
  public static final RejectReason AMOUNT_OUT_OF_RANGE = new RejectReason("amount_out_of_range");

  /** The capture mode is not supported. */
  public static final RejectReason CAPTURE_MODE_NOT_SUPPORTED =
      new RejectReason("capture_mode_not_supported");

  /** The POS has no 3D Secure. */
  public static final RejectReason POS_NO_THREE_DS = new RejectReason("pos_no_three_ds");

  /** The POS has no non-3D Secure. */
  public static final RejectReason POS_NO_NON_THREE_DS = new RejectReason("pos_no_non_three_ds");

  /** The contract has no 3D Secure. */
  public static final RejectReason CONTRACT_NO_THREE_DS = new RejectReason("contract_no_three_ds");

  /** The contract has no non-3D Secure. */
  public static final RejectReason CONTRACT_NO_NON_THREE_DS =
      new RejectReason("contract_no_non_three_ds");

  /** The card is not enrolled in 3D Secure. */
  public static final RejectReason CARD_NOT_ENROLLED = new RejectReason("card_not_enrolled");

  /** The issuer requires 3D Secure. */
  public static final RejectReason ISSUER_REQUIRES_THREE_DS =
      new RejectReason("issuer_requires_three_ds");

  /** The request requires 3D Secure. */
  public static final RejectReason REQUEST_REQUIRES_THREE_DS =
      new RejectReason("request_requires_three_ds");

  /** The contract allows hosted flows only. */
  public static final RejectReason CONTRACT_HOSTED_FLOWS_ONLY =
      new RejectReason("contract_hosted_flows_only");

  /** The POS has no hosted flow. */
  public static final RejectReason POS_NO_HOSTED_FLOW = new RejectReason("pos_no_hosted_flow");

  /** The contract has no hosted flow. */
  public static final RejectReason CONTRACT_NO_HOSTED_FLOW =
      new RejectReason("contract_no_hosted_flow");

  /** Installments are not supported. */
  public static final RejectReason INSTALLMENTS_NOT_SUPPORTED =
      new RejectReason("installments_not_supported");

  /** Installments need a domestic card. */
  public static final RejectReason INSTALLMENTS_REQUIRES_DOMESTIC_CARD =
      new RejectReason("installments_requires_domestic_card");

  /** Reuse is not supported. */
  public static final RejectReason REUSE_NOT_SUPPORTED = new RejectReason("reuse_not_supported");

  /** No provider token for the saved method. */
  public static final RejectReason NO_PROVIDER_TOKEN = new RejectReason("no_provider_token");

  /** A pinned config was not found. */
  public static final RejectReason PINNED_CONFIG_NOT_FOUND =
      new RejectReason("pinned_config_not_found");

  /** Other configs were pinned. */
  public static final RejectReason NOT_PINNED = new RejectReason("not_pinned");

  /** A retry needs a customer. */
  public static final RejectReason RETRY_REQUIRES_CUSTOMER =
      new RejectReason("retry_requires_customer");

  /** The plan already has the most candidates allowed. */
  public static final RejectReason MAX_CANDIDATES_EXCEEDED =
      new RejectReason("max_candidates_exceeded");

  private static final List<RejectReason> KNOWN =
      List.of(
          PROVIDER_DISABLED,
          PROVIDER_MAINTENANCE,
          METHOD_RESTRICTED,
          METHOD_NOT_AVAILABLE_IN_ACCOUNT_COUNTRY,
          PROVIDER_NOT_AVAILABLE_IN_ACCOUNT_COUNTRY,
          CONFIG_DISABLED,
          CONFIG_INVALID_AGAINST_DEFINITION,
          METHOD_KIND_NOT_REQUESTED,
          METHOD_NOT_SUPPORTED,
          METHOD_NOT_ALLOWED,
          NO_ACCEPTANCE_NETWORK,
          CURRENCY_NOT_SUPPORTED,
          CUSTOMER_COUNTRY_NOT_SUPPORTED,
          AMOUNT_OUT_OF_RANGE,
          CAPTURE_MODE_NOT_SUPPORTED,
          POS_NO_THREE_DS,
          POS_NO_NON_THREE_DS,
          CONTRACT_NO_THREE_DS,
          CONTRACT_NO_NON_THREE_DS,
          CARD_NOT_ENROLLED,
          ISSUER_REQUIRES_THREE_DS,
          REQUEST_REQUIRES_THREE_DS,
          CONTRACT_HOSTED_FLOWS_ONLY,
          POS_NO_HOSTED_FLOW,
          CONTRACT_NO_HOSTED_FLOW,
          INSTALLMENTS_NOT_SUPPORTED,
          INSTALLMENTS_REQUIRES_DOMESTIC_CARD,
          REUSE_NOT_SUPPORTED,
          NO_PROVIDER_TOKEN,
          PINNED_CONFIG_NOT_FOUND,
          NOT_PINNED,
          RETRY_REQUIRES_CUSTOMER,
          MAX_CANDIDATES_EXCEEDED);

  private RejectReason(String value) {
    super(value);
  }

  /**
   * The constant for {@code value}, or a new instance that keeps a value this version of the SDK
   * does not know yet.
   *
   * @param value the value as the API spells it
   * @return the matching constant, or an unknown value
   */
  @JsonCreator
  public static RejectReason of(String value) {
    for (RejectReason known : KNOWN) {
      if (known.value().equals(value)) {
        return known;
      }
    }
    return new RejectReason(value);
  }

  /**
   * The values this version of the SDK knows.
   *
   * @return the known values, in declaration order
   */
  public static List<RejectReason> values() {
    return KNOWN;
  }
}
