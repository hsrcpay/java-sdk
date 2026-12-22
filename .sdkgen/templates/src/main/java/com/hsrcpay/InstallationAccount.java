{{ header }}

package com.hsrcpay;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * An account the installation was granted, with what it may do there.
 *
 * @param accountId the account id; pass it as {@code accountId} on calls made with the token
 * @param permissions granted actions by resource, for example {@code payments -> [read, write]}
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record InstallationAccount(
    @JsonProperty(value = "account_id", required = true) String accountId,
    @JsonProperty("permissions") Map<String, List<String>> permissions) {
  /** Copies the permissions, so the value is immutable. */
  public InstallationAccount {
    permissions = permissions == null ? Map.of() : Map.copyOf(permissions);
  }
}
