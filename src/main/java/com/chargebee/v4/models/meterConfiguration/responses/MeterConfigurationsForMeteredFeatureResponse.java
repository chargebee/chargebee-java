package com.chargebee.v4.models.meterConfiguration.responses;

import java.util.List;

import com.chargebee.v4.models.meterConfiguration.MeterConfiguration;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.MeterConfigurationService;
import com.chargebee.v4.models.meterConfiguration.params.MeterConfigurationsForMeteredFeatureParams;

/**
 * Immutable response object for MeterConfigurationsForMeteredFeature operation. Contains paginated
 * list data.
 */
public final class MeterConfigurationsForMeteredFeatureResponse {

  private final List<MeterConfigurationMeterConfigurationsForMeteredFeatureItem> list;

  private final String nextOffset;

  private final String meteredFeatureId;

  private final MeterConfigurationService service;
  private final MeterConfigurationsForMeteredFeatureParams originalParams;
  private final Response httpResponse;

  private MeterConfigurationsForMeteredFeatureResponse(
      List<MeterConfigurationMeterConfigurationsForMeteredFeatureItem> list,
      String nextOffset,
      String meteredFeatureId,
      MeterConfigurationService service,
      MeterConfigurationsForMeteredFeatureParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.meteredFeatureId = meteredFeatureId;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into MeterConfigurationsForMeteredFeatureResponse object (no service
   * context). Use this when you only need to read a single page (no nextPage()).
   */
  public static MeterConfigurationsForMeteredFeatureResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<MeterConfigurationMeterConfigurationsForMeteredFeatureItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              MeterConfigurationMeterConfigurationsForMeteredFeatureItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new MeterConfigurationsForMeteredFeatureResponse(
          list, nextOffset, null, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse MeterConfigurationsForMeteredFeatureResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into MeterConfigurationsForMeteredFeatureResponse object with service
   * context for pagination (enables nextPage()).
   */
  public static MeterConfigurationsForMeteredFeatureResponse fromJson(
      String json,
      MeterConfigurationService service,
      MeterConfigurationsForMeteredFeatureParams originalParams,
      String meteredFeatureId,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<MeterConfigurationMeterConfigurationsForMeteredFeatureItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"),
              MeterConfigurationMeterConfigurationsForMeteredFeatureItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new MeterConfigurationsForMeteredFeatureResponse(
          list, nextOffset, meteredFeatureId, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse MeterConfigurationsForMeteredFeatureResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<MeterConfigurationMeterConfigurationsForMeteredFeatureItem> getList() {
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
  public MeterConfigurationsForMeteredFeatureResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    MeterConfigurationsForMeteredFeatureParams nextParams =
        (originalParams != null
                ? originalParams.toBuilder()
                : MeterConfigurationsForMeteredFeatureParams.builder())
            .offset(nextOffset)
            .build();

    return service.meterConfigurationsForMeteredFeature(meteredFeatureId, nextParams);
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
    return "MeterConfigurationsForMeteredFeatureResponse{"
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

    MeterConfigurationsForMeteredFeatureResponse that =
        (MeterConfigurationsForMeteredFeatureResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class MeterConfigurationMeterConfigurationsForMeteredFeatureItem {

    private MeterConfiguration meterConfiguration;

    public MeterConfiguration getMeterConfiguration() {
      return meterConfiguration;
    }

    public static MeterConfigurationMeterConfigurationsForMeteredFeatureItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static MeterConfigurationMeterConfigurationsForMeteredFeatureItem fromJson(
        JsonObject jsonObj) {
      MeterConfigurationMeterConfigurationsForMeteredFeatureItem item =
          new MeterConfigurationMeterConfigurationsForMeteredFeatureItem();

      JsonObject __meterConfigurationObj = JsonUtil.getJsonObject(jsonObj, "meter_configuration");
      if (__meterConfigurationObj != null) {
        item.meterConfiguration = MeterConfiguration.fromJson(__meterConfigurationObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "MeterConfigurationMeterConfigurationsForMeteredFeatureItem{"
          + "meterConfiguration="
          + meterConfiguration
          + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      MeterConfigurationMeterConfigurationsForMeteredFeatureItem that =
          (MeterConfigurationMeterConfigurationsForMeteredFeatureItem) o;
      return java.util.Objects.equals(meterConfiguration, that.meterConfiguration);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(meterConfiguration);
    }
  }
}
