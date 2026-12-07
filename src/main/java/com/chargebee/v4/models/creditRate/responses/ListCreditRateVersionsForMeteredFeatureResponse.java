package com.chargebee.v4.models.creditRate.responses;

import java.util.List;

import com.chargebee.v4.models.creditRate.CreditRate;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.CreditRateService;
import com.chargebee.v4.models.creditRate.params.ListCreditRateVersionsForMeteredFeatureParams;

/**
 * Immutable response object for ListCreditRateVersionsForMeteredFeature operation. Contains
 * paginated list data.
 */
public final class ListCreditRateVersionsForMeteredFeatureResponse {

  private final List<CreditRateListCreditRateVersionsForMeteredFeatureItem> list;

  private final String nextOffset;

  private final String meteredFeatureId;

  private final CreditRateService service;
  private final ListCreditRateVersionsForMeteredFeatureParams originalParams;
  private final Response httpResponse;

  private ListCreditRateVersionsForMeteredFeatureResponse(
      List<CreditRateListCreditRateVersionsForMeteredFeatureItem> list,
      String nextOffset,
      String meteredFeatureId,
      CreditRateService service,
      ListCreditRateVersionsForMeteredFeatureParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.meteredFeatureId = meteredFeatureId;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into ListCreditRateVersionsForMeteredFeatureResponse object (no service
   * context). Use this when you only need to read a single page (no nextPage()).
   */
  public static ListCreditRateVersionsForMeteredFeatureResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<CreditRateListCreditRateVersionsForMeteredFeatureItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              CreditRateListCreditRateVersionsForMeteredFeatureItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new ListCreditRateVersionsForMeteredFeatureResponse(
          list, nextOffset, null, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse ListCreditRateVersionsForMeteredFeatureResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into ListCreditRateVersionsForMeteredFeatureResponse object with service
   * context for pagination (enables nextPage()).
   */
  public static ListCreditRateVersionsForMeteredFeatureResponse fromJson(
      String json,
      CreditRateService service,
      ListCreditRateVersionsForMeteredFeatureParams originalParams,
      String meteredFeatureId,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<CreditRateListCreditRateVersionsForMeteredFeatureItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              CreditRateListCreditRateVersionsForMeteredFeatureItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new ListCreditRateVersionsForMeteredFeatureResponse(
          list, nextOffset, meteredFeatureId, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse ListCreditRateVersionsForMeteredFeatureResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<CreditRateListCreditRateVersionsForMeteredFeatureItem> getList() {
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
  public ListCreditRateVersionsForMeteredFeatureResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    ListCreditRateVersionsForMeteredFeatureParams nextParams =
        (originalParams != null
                ? originalParams.toBuilder()
                : ListCreditRateVersionsForMeteredFeatureParams.builder())
            .offset(nextOffset)
            .build();

    return service.listCreditRateVersionsForMeteredFeature(meteredFeatureId, nextParams);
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
    return "ListCreditRateVersionsForMeteredFeatureResponse{"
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

    ListCreditRateVersionsForMeteredFeatureResponse that =
        (ListCreditRateVersionsForMeteredFeatureResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class CreditRateListCreditRateVersionsForMeteredFeatureItem {

    private CreditRate creditRate;

    public CreditRate getCreditRate() {
      return creditRate;
    }

    public static CreditRateListCreditRateVersionsForMeteredFeatureItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static CreditRateListCreditRateVersionsForMeteredFeatureItem fromJson(
        JsonObject jsonObj) {
      CreditRateListCreditRateVersionsForMeteredFeatureItem item =
          new CreditRateListCreditRateVersionsForMeteredFeatureItem();

      JsonObject __creditRateObj = JsonUtil.getJsonObject(jsonObj, "credit_rate");
      if (__creditRateObj != null) {
        item.creditRate = CreditRate.fromJson(__creditRateObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "CreditRateListCreditRateVersionsForMeteredFeatureItem{"
          + "creditRate="
          + creditRate
          + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      CreditRateListCreditRateVersionsForMeteredFeatureItem that =
          (CreditRateListCreditRateVersionsForMeteredFeatureItem) o;
      return java.util.Objects.equals(creditRate, that.creditRate);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(creditRate);
    }
  }
}
