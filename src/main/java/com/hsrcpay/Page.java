package com.hsrcpay;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import java.util.List;

/**
 * One page of a list endpoint. Pages start at 1.
 *
 * @param <T> the item type
 * @param data the items of this page
 * @param total number of items across all pages
 * @param page number of this page, starting at 1
 * @param limit page size that was applied
 * @param pages number of pages
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record Page<T>(
    @JsonProperty(value = "data", required = true) List<T> data,
    @JsonProperty(value = "total", required = true) long total,
    @JsonProperty(value = "page", required = true) long page,
    @JsonProperty(value = "limit", required = true) long limit,
    @JsonProperty(value = "pages", required = true) long pages) {

  /** Copies the items so the page stays immutable. */
  public Page {
    data = Models.list(data);
  }

  /**
   * Whether a page comes after this one.
   *
   * @return {@code true} when {@code page < pages}
   */
  public boolean hasNext() {
    return page < pages;
  }
}
