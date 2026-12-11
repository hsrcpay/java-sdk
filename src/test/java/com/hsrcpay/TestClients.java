package com.hsrcpay;

import com.hsrcpay.testing.MockServer;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** Clients pointed at a {@link MockServer}, with waits between retries recorded, not slept. */
public final class TestClients {
  /** A secret test key. */
  public static final String SECRET_KEY = "sk_test_51xyzSECRET";

  /** A publishable test key. */
  public static final String PUBLISHABLE_KEY = "pk_test_51xyzPUBLIC";

  /** Waits the last built client asked for, in order. */
  public final List<Duration> sleeps = new CopyOnWriteArrayList<>();

  /**
   * A builder for a secret-key client on {@code server} that records its waits.
   *
   * @param server the mock server
   * @return the builder
   */
  public ClientBuilder<HsrcpayClient> builder(MockServer server) {
    return HsrcpayClient.builder(SECRET_KEY).baseUrl(server.url()).sleeper(sleeps::add);
  }

  /**
   * A secret-key client on {@code server}.
   *
   * @param server the mock server
   * @return the client
   */
  public HsrcpayClient client(MockServer server) {
    return builder(server).build();
  }

  /**
   * A publishable-key client on {@code server}.
   *
   * @param server the mock server
   * @return the client
   */
  public HsrcpayPublicClient publicClient(MockServer server) {
    return HsrcpayPublicClient.builder(PUBLISHABLE_KEY)
        .baseUrl(server.url())
        .sleeper(sleeps::add)
        .build();
  }
}
