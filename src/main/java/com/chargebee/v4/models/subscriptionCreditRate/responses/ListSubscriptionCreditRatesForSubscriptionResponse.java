package com.chargebee.v4.models.subscriptionCreditRate.responses;

import java.util.List;

import com.chargebee.v4.models.subscriptionCreditRate.SubscriptionCreditRate;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.SubscriptionCreditRateService;
import com.chargebee.v4.models.subscriptionCreditRate.params.ListSubscriptionCreditRatesForSubscriptionParams;

/**
 * Immutable response object for ListSubscriptionCreditRatesForSubscription operation. Contains
 * paginated list data.
 */
public final class ListSubscriptionCreditRatesForSubscriptionResponse {

  private final List<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem> list;

  private final String nextOffset;

  private final String subscriptionId;

  private final SubscriptionCreditRateService service;
  private final ListSubscriptionCreditRatesForSubscriptionParams originalParams;
  private final Response httpResponse;

  private ListSubscriptionCreditRatesForSubscriptionResponse(
      List<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem> list,
      String nextOffset,
      String subscriptionId,
      SubscriptionCreditRateService service,
      ListSubscriptionCreditRatesForSubscriptionParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.subscriptionId = subscriptionId;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into ListSubscriptionCreditRatesForSubscriptionResponse object (no service
   * context). Use this when you only need to read a single page (no nextPage()).
   */
  public static ListSubscriptionCreditRatesForSubscriptionResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new ListSubscriptionCreditRatesForSubscriptionResponse(
          list, nextOffset, null, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse ListSubscriptionCreditRatesForSubscriptionResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into ListSubscriptionCreditRatesForSubscriptionResponse object with service
   * context for pagination (enables nextPage()).
   */
  public static ListSubscriptionCreditRatesForSubscriptionResponse fromJson(
      String json,
      SubscriptionCreditRateService service,
      ListSubscriptionCreditRatesForSubscriptionParams originalParams,
      String subscriptionId,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new ListSubscriptionCreditRatesForSubscriptionResponse(
          list, nextOffset, subscriptionId, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse ListSubscriptionCreditRatesForSubscriptionResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem> getList() {
    return list;
  }

  /** Get the nextOffset from the response. */
  public String getNextOffset() {
    return nextOffset;
  }

  /** Check if there are more pages available. */
  public boolean hasNextPage() {
    return nextOffset != null && !nextOffset.isEmpty();
  }

  /**
   * Get the next page of results.
   *
   * @throws ChargebeeException if unable to fetch next page
   */
  public ListSubscriptionCreditRatesForSubscriptionResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    ListSubscriptionCreditRatesForSubscriptionParams nextParams =
        (originalParams != null
                ? originalParams.toBuilder()
                : ListSubscriptionCreditRatesForSubscriptionParams.builder())
            .offset(nextOffset)
            .build();

    return service.listSubscriptionCreditRatesForSubscription(subscriptionId, nextParams);
  }

  /** Get the raw response payload as JSON string. */
  public String responsePayload() {
    return httpResponse != null ? httpResponse.getBodyAsString() : null;
  }

  /** Get the HTTP status code. */
  public int httpStatus() {
    return httpResponse != null ? httpResponse.getStatusCode() : 0;
  }

  /** Get response headers. */
  public java.util.Map<String, java.util.List<String>> headers() {
    return httpResponse != null ? httpResponse.getHeaders() : java.util.Collections.emptyMap();
  }

  /** Get a specific header value. */
  public java.util.List<String> header(String name) {
    if (httpResponse == null) return null;
    return httpResponse.getHeaders().entrySet().stream()
        .filter(e -> e.getKey().equalsIgnoreCase(name))
        .map(java.util.Map.Entry::getValue)
        .findFirst()
        .orElse(null);
  }

  @Override
  public String toString() {
    return "ListSubscriptionCreditRatesForSubscriptionResponse{"
        + "list="
        + list
        + ", nextOffset="
        + nextOffset
        + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    ListSubscriptionCreditRatesForSubscriptionResponse that =
        (ListSubscriptionCreditRatesForSubscriptionResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem {

    private SubscriptionCreditRate subscriptionCreditRate;

    public SubscriptionCreditRate getSubscriptionCreditRate() {
      return subscriptionCreditRate;
    }

    public static SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem fromJson(
        String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem fromJson(
        JsonObject jsonObj) {
      SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem item =
          new SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem();

      JsonObject __subscriptionCreditRateObj =
          JsonUtil.getJsonObject(jsonObj, "subscription_credit_rate");
      if (__subscriptionCreditRateObj != null) {
        item.subscriptionCreditRate = SubscriptionCreditRate.fromJson(__subscriptionCreditRateObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem{"
          + "subscriptionCreditRate="
          + subscriptionCreditRate
          + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem that =
          (SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionItem) o;
      return java.util.Objects.equals(subscriptionCreditRate, that.subscriptionCreditRate);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(subscriptionCreditRate);
    }
  }
}
