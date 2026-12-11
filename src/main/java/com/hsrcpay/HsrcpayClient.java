package com.hsrcpay;

import com.hsrcpay.internal.ApiKeys;
import com.hsrcpay.internal.Transport;
import com.hsrcpay.service.Accounts;
import com.hsrcpay.service.BillingSettingsApi;
import com.hsrcpay.service.Charges;
import com.hsrcpay.service.CheckoutSessions;
import com.hsrcpay.service.Customers;
import com.hsrcpay.service.Disputes;
import com.hsrcpay.service.Entitlements;
import com.hsrcpay.service.Features;
import com.hsrcpay.service.Invoices;
import com.hsrcpay.service.MeterEvents;
import com.hsrcpay.service.Meters;
import com.hsrcpay.service.PaymentLinks;
import com.hsrcpay.service.PaymentMethods;
import com.hsrcpay.service.PaymentProviderConfigs;
import com.hsrcpay.service.PaymentProviders;
import com.hsrcpay.service.Payments;
import com.hsrcpay.service.Prices;
import com.hsrcpay.service.Products;
import com.hsrcpay.service.Refunds;
import com.hsrcpay.service.Reports;
import com.hsrcpay.service.RoutingPlans;
import com.hsrcpay.service.RoutingPolicy;
import com.hsrcpay.service.Search;
import com.hsrcpay.service.Subscriptions;
import com.hsrcpay.service.Transactions;
import com.hsrcpay.service.Webhooks;

/**
 * Server-side client for a secret key ({@code sk_live_...} or {@code sk_test_...}): the full
 * account API.
 *
 * <p>A key that contains {@code _test_} works in the sandbox; there is no separate environment
 * option. The client is thread-safe and holds one connection pool: create it once and reuse it.
 *
 * <pre>{@code
 * HsrcpayClient client = HsrcpayClient.create(System.getenv("HSRCPAY_API_KEY"));
 * Refund refund = client.refunds().retrieve("re_test_123").execute();
 * }</pre>
 *
 * <p>Plugins connected through OAuth use {@link #withAccessToken} with an installation access token
 * instead of a secret key; see {@link com.hsrcpay.oauth.OAuth}.
 */
public final class HsrcpayClient {
  private final Transport transport;

  private HsrcpayClient(Transport transport) {
    this.transport = transport;
  }

  /**
   * Creates a client with the default settings.
   *
   * @param apiKey a secret key
   * @return the client
   * @throws HsrcpayValidationException when the key is empty, is a publishable key or is not an API
   *     key
   */
  public static HsrcpayClient create(String apiKey) {
    return builder(apiKey).build();
  }

  /**
   * Starts a client with custom settings.
   *
   * @param apiKey a secret key
   * @return the builder
   */
  public static ClientBuilder<HsrcpayClient> builder(String apiKey) {
    return new ClientBuilder<>(
        apiKey, ClientBuilder.Credential.SECRET, "HsrcpayClient", HsrcpayClient::new);
  }

  /**
   * Starts a client that authenticates with an installation access token, the {@code access_token}
   * of {@link com.hsrcpay.oauth.OAuth#exchangeCode}. Name the account with {@code accountId} on
   * each call, as with a secret key. Access tokens live 15 minutes: refresh them with {@link
   * com.hsrcpay.oauth.OAuth#refresh} and build a new client.
   *
   * @param accessToken the installation access token
   * @return the builder
   */
  public static ClientBuilder<HsrcpayClient> withAccessToken(String accessToken) {
    return new ClientBuilder<>(
        accessToken, ClientBuilder.Credential.ACCESS_TOKEN, "HsrcpayClient", HsrcpayClient::new);
  }

  /**
   * Whether this client works in the sandbox, which is the case when its key contains {@code
   * _test_}.
   *
   * @return whether the key is a test key
   */
  public boolean isTestMode() {
    return KeyKind.isTestKey(transport.apiKey());
  }

  /**
   * The API origin this client talks to.
   *
   * @return the base URL
   */
  public String baseUrl() {
    return transport.baseUrl();
  }

  /**
   * The account: {@code retrieve}, {@code update}, its {@code settings} and its {@code activity}.
   *
   * @return the API
   */
  public Accounts account() {
    return new Accounts(transport);
  }

  /**
   * Billing settings: {@code retrieve} and {@code update}.
   *
   * @return the API
   */
  public BillingSettingsApi billingSettings() {
    return new BillingSettingsApi(transport);
  }

  /**
   * Charges: {@code retrieve} and {@code list}.
   *
   * @return the API
   */
  public Charges charges() {
    return new Charges(transport);
  }

  /**
   * Checkout sessions: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code
   * expire}, {@code search}.
   *
   * @return the API
   */
  public CheckoutSessions checkoutSessions() {
    return new CheckoutSessions(transport);
  }

  /**
   * Customers: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code delete}, plus
   * {@code addresses()}, {@code credits()} and {@code entitlements()}.
   *
   * @return the API
   */
  public Customers customers() {
    return new Customers(transport);
  }

  /**
   * Disputes: {@code list}, {@code retrieve}, {@code update}, {@code accept}, {@code createTest}
   * and {@code closeTest}.
   *
   * @return the API
   */
  public Disputes disputes() {
    return new Disputes(transport);
  }

  /**
   * Entitlement checks: {@code check}.
   *
   * @return the API
   */
  public Entitlements entitlements() {
    return new Entitlements(transport);
  }

  /**
   * Features: {@code create}, {@code list}, {@code retrieve}, {@code update}, {@code archive}.
   *
   * @return the API
   */
  public Features features() {
    return new Features(transport);
  }

  /**
   * Invoices: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code delete},
   * {@code finalize}, {@code markPaid}, {@code markUncollectible}, {@code void} and {@code
   * lines()}.
   *
   * @return the API
   */
  public Invoices invoices() {
    return new Invoices(transport);
  }

  /**
   * Meters: {@code create}, {@code list}, {@code retrieve}, {@code update}, {@code deactivate},
   * {@code reactivate} and {@code eventSummaries}.
   *
   * @return the API
   */
  public Meters meters() {
    return new Meters(transport);
  }

  /**
   * Usage events: {@code ingest}.
   *
   * @return the API
   */
  public MeterEvents meterEvents() {
    return new MeterEvents(transport);
  }

  /**
   * Payment links: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code archive},
   * {@code open}, {@code stats}.
   *
   * @return the API
   */
  public PaymentLinks paymentLinks() {
    return new PaymentLinks(transport);
  }

  /**
   * Payment methods: {@code list}, {@code retrieve}, {@code create}, {@code attach}, {@code detach}
   * and {@code delete}.
   *
   * @return the API
   */
  public PaymentMethods paymentMethods() {
    return new PaymentMethods(transport);
  }

  /**
   * Connections to payment providers: {@code list}, {@code create}, {@code retrieve}, {@code
   * update}, {@code delete}, {@code routing}, and their {@code fee_rules}.
   *
   * @return the API
   */
  public PaymentProviderConfigs paymentProviderConfigs() {
    return new PaymentProviderConfigs(transport);
  }

  /**
   * The provider catalog: {@code list} and {@code retrieve}.
   *
   * @return the API
   */
  public PaymentProviders paymentProviders() {
    return new PaymentProviders(transport);
  }

  /**
   * Payments: {@code create}, {@code retrieve}, {@code list}, {@code confirm}, {@code capture},
   * {@code cancel}, {@code refund}, {@code accept}, {@code methods} and {@code timeline}.
   *
   * @return the API
   */
  public Payments payments() {
    return new Payments(transport);
  }

  /**
   * Prices of the whole account: {@code list} and {@code retrieve}. Create and change prices with
   * {@code products().prices()}.
   *
   * @return the API
   */
  public Prices prices() {
    return new Prices(transport);
  }

  /**
   * Products: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code updateStatus},
   * {@code delete}, {@code usage}, plus the {@code prices()} and {@code features()} of a product.
   *
   * @return the API
   */
  public Products products() {
    return new Products(transport);
  }

  /**
   * Refunds: {@code retrieve} and {@code list}.
   *
   * @return the API
   */
  public Refunds refunds() {
    return new Refunds(transport);
  }

  /**
   * Reports: {@code paymentsSummary} and {@code export}.
   *
   * @return the API
   */
  public Reports reports() {
    return new Reports(transport);
  }

  /**
   * Routing plans: {@code retrieve} and {@code list}.
   *
   * @return the API
   */
  public RoutingPlans routingPlans() {
    return new RoutingPlans(transport);
  }

  /**
   * Routing policy: {@code retrieve}, {@code save}, {@code disable}, {@code simulate} and {@code
   * versions()}.
   *
   * @return the API
   */
  public RoutingPolicy routingPolicy() {
    return new RoutingPolicy(transport);
  }

  /**
   * Search across the resources of an account.
   *
   * @return the API
   */
  public Search search() {
    return new Search(transport);
  }

  /**
   * Subscriptions: {@code create}, {@code retrieve}, {@code list}, {@code update}, {@code cancel},
   * {@code resume} and {@code changes()}.
   *
   * @return the API
   */
  public Subscriptions subscriptions() {
    return new Subscriptions(transport);
  }

  /**
   * Transactions: {@code retrieve}.
   *
   * @return the API
   */
  public Transactions transactions() {
    return new Transactions(transport);
  }

  /**
   * Webhook endpoints: {@code list}, {@code create}, {@code retrieve}, {@code update}, {@code
   * delete}, {@code secret}, and their {@code deliveries}.
   *
   * @return the API
   */
  public Webhooks webhooks() {
    return new Webhooks(transport);
  }

  @Override
  public String toString() {
    return "HsrcpayClient[apiKey="
        + ApiKeys.masked(transport.apiKey())
        + ", baseUrl="
        + transport.baseUrl()
        + "]";
  }
}
