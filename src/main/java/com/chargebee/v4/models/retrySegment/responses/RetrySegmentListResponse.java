package com.chargebee.v4.models.retrySegment.responses;

import java.util.List;

import com.chargebee.v4.models.retrySegment.RetrySegment;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.RetrySegmentService;
import com.chargebee.v4.models.retrySegment.params.RetrySegmentListParams;

/** Immutable response object for RetrySegmentList operation. Contains paginated list data. */
public final class RetrySegmentListResponse {

  private final List<RetrySegmentListItem> list;

  private final String nextOffset;

  private final RetrySegmentService service;
  private final RetrySegmentListParams originalParams;
  private final Response httpResponse;

  private RetrySegmentListResponse(
      List<RetrySegmentListItem> list,
      String nextOffset,
      RetrySegmentService service,
      RetrySegmentListParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into RetrySegmentListResponse object (no service context). Use this when
   * you only need to read a single page (no nextPage()).
   */
  public static RetrySegmentListResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<RetrySegmentListItem> list =
          JsonUtil.mapArray(JsonUtil.getJsonArray(jsonObj, "list"), RetrySegmentListItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new RetrySegmentListResponse(list, nextOffset, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse RetrySegmentListResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into RetrySegmentListResponse object with service context for pagination
   * (enables nextPage()).
   */
  public static RetrySegmentListResponse fromJson(
      String json,
      RetrySegmentService service,
      RetrySegmentListParams originalParams,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<RetrySegmentListItem> list =
          JsonUtil.mapArray(JsonUtil.getJsonArray(jsonObj, "list"), RetrySegmentListItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new RetrySegmentListResponse(list, nextOffset, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse RetrySegmentListResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<RetrySegmentListItem> getList() {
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
  public RetrySegmentListResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    RetrySegmentListParams nextParams =
        (originalParams != null ? originalParams.toBuilder() : RetrySegmentListParams.builder())
            .offset(nextOffset)
            .build();

    return service.list(nextParams);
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
    return "RetrySegmentListResponse{" + "list=" + list + ", nextOffset=" + nextOffset + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    RetrySegmentListResponse that = (RetrySegmentListResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class RetrySegmentListItem {

    private RetrySegment retrySegment;

    public RetrySegment getRetrySegment() {
      return retrySegment;
    }

    public static RetrySegmentListItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static RetrySegmentListItem fromJson(JsonObject jsonObj) {
      RetrySegmentListItem item = new RetrySegmentListItem();

      JsonObject __retrySegmentObj = JsonUtil.getJsonObject(jsonObj, "retry_segment");
      if (__retrySegmentObj != null) {
        item.retrySegment = RetrySegment.fromJson(__retrySegmentObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "RetrySegmentListItem{" + "retrySegment=" + retrySegment + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      RetrySegmentListItem that = (RetrySegmentListItem) o;
      return java.util.Objects.equals(retrySegment, that.retrySegment);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(retrySegment);
    }
  }
}
