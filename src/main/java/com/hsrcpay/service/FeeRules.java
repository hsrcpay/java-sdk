package com.hsrcpay.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.hsrcpay.Call;
import com.hsrcpay.internal.Request;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.model.FeeRule;
import com.hsrcpay.model.FeeRuleOptions;
import com.hsrcpay.param.CreateFeeRule;
import com.hsrcpay.param.UpdateFeeRule;
import java.util.List;

/**
 * The fee rules API. Get it with {@code PaymentProviderConfigs.feeRules()}.
 *
 * <p>A fee rule says what the provider charges for payments that match it: a percentage plus a
 * fixed amount. The match (method key, installments, card origin, currency) is unique per config.
 */
public final class FeeRules {
  private final Transport transport;

  /**
   * Used by the clients; get this API from the client instead.
   *
   * @param transport the transport of the client
   */
  public FeeRules(Transport transport) {
    this.transport = transport;
  }

  /**
   * Returns every fee rule of a config, as a plain list, ordered by method key (any method first),
   * installments, card origin and currency. <code>
   * GET /v1/payment-provider-configs/&#123;id&#125;/fee-rules</code>
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<List<FeeRule>> list(String configId) {
    return Call.data(
        transport,
        Request.get("v1", "payment-provider-configs", configId, "fee-rules"),
        new TypeReference<List<FeeRule>>() {});
  }

  /**
   * Adds a fee rule. A match that another rule already has fails with 409 naming that rule. <code>
   * POST /v1/payment-provider-configs/&#123;id&#125;/fee-rules</code>
   *
   * @param configId the config id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<FeeRule> create(String configId, CreateFeeRule params) {
    Request request =
        Request.post("v1", "payment-provider-configs", configId, "fee-rules").json(params);
    return Call.data(transport, request, new TypeReference<FeeRule>() {});
  }

  /**
   * Changes a fee rule. Fields left out keep their value; {@code null} on a match field sets it to
   * "any". <code>PUT /v1/payment-provider-configs/&#123;id&#125;/fee-rules/&#123;rule_id&#125;
   * </code>
   *
   * @param configId the config id
   * @param ruleId the rule id
   * @param params the parameters
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<FeeRule> update(String configId, String ruleId, UpdateFeeRule params) {
    Request request =
        Request.put("v1", "payment-provider-configs", configId, "fee-rules", ruleId).json(params);
    return Call.data(transport, request, new TypeReference<FeeRule>() {});
  }

  /**
   * Same as {@link #update} with empty parameters.
   *
   * @param configId the config id
   * @param ruleId the rule id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<FeeRule> update(String configId, String ruleId) {
    return update(configId, ruleId, UpdateFeeRule.empty());
  }

  /**
   * Deletes a fee rule. Returns {@code true} on success. <code>
   * DELETE /v1/payment-provider-configs/&#123;id&#125;/fee-rules/&#123;rule_id&#125;</code>
   *
   * @param configId the config id
   * @param ruleId the rule id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<Boolean> delete(String configId, String ruleId) {
    return Call.data(
        transport,
        Request.delete("v1", "payment-provider-configs", configId, "fee-rules", ruleId),
        new TypeReference<Boolean>() {});
  }

  /**
   * Returns what a fee rule of this config can match: the allowed method keys with their
   * installment counts, card origins, currencies and the percent range. <code>
   * GET /v1/payment-provider-configs/&#123;id&#125;/fee-rules/options</code>
   *
   * @param configId the config id
   * @return the call; run it with {@code execute()} or {@code executeAsync()}
   */
  public Call<FeeRuleOptions> options(String configId) {
    return Call.data(
        transport,
        Request.get("v1", "payment-provider-configs", configId, "fee-rules", "options"),
        new TypeReference<FeeRuleOptions>() {});
  }
}
