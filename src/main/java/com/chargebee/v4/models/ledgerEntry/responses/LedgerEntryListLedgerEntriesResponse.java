package com.chargebee.v4.models.ledgerEntry.responses;

import java.util.List;

import com.chargebee.v4.models.ledgerEntry.LedgerEntry;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.LedgerEntryService;
import com.chargebee.v4.models.ledgerEntry.params.LedgerEntryListLedgerEntriesParams;

/**
 * Immutable response object for LedgerEntryListLedgerEntries operation. Contains paginated list
 * data.
 */
public final class LedgerEntryListLedgerEntriesResponse {

  private final List<LedgerEntryListLedgerEntriesItem> list;

  private final String nextOffset;

  private final LedgerEntryService service;
  private final LedgerEntryListLedgerEntriesParams originalParams;
  private final Response httpResponse;

  private LedgerEntryListLedgerEntriesResponse(
      List<LedgerEntryListLedgerEntriesItem> list,
      String nextOffset,
      LedgerEntryService service,
      LedgerEntryListLedgerEntriesParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into LedgerEntryListLedgerEntriesResponse object (no service context). Use
   * this when you only need to read a single page (no nextPage()).
   */
  public static LedgerEntryListLedgerEntriesResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<LedgerEntryListLedgerEntriesItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"), LedgerEntryListLedgerEntriesItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new LedgerEntryListLedgerEntriesResponse(list, nextOffset, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse LedgerEntryListLedgerEntriesResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into LedgerEntryListLedgerEntriesResponse object with service context for
   * pagination (enables nextPage()).
   */
  public static LedgerEntryListLedgerEntriesResponse fromJson(
      String json,
      LedgerEntryService service,
      LedgerEntryListLedgerEntriesParams originalParams,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<LedgerEntryListLedgerEntriesItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"), LedgerEntryListLedgerEntriesItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new LedgerEntryListLedgerEntriesResponse(
          list, nextOffset, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse LedgerEntryListLedgerEntriesResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<LedgerEntryListLedgerEntriesItem> getList() {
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
  public LedgerEntryListLedgerEntriesResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    LedgerEntryListLedgerEntriesParams nextParams =
        (originalParams != null
                ? originalParams.toBuilder()
                : LedgerEntryListLedgerEntriesParams.builder())
            .offset(nextOffset)
            .build();

    return service.listLedgerEntries(nextParams);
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
    return "LedgerEntryListLedgerEntriesResponse{"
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

    LedgerEntryListLedgerEntriesResponse that = (LedgerEntryListLedgerEntriesResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class LedgerEntryListLedgerEntriesItem {

    private LedgerEntry ledgerEntry;

    public LedgerEntry getLedgerEntry() {
      return ledgerEntry;
    }

    public static LedgerEntryListLedgerEntriesItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static LedgerEntryListLedgerEntriesItem fromJson(JsonObject jsonObj) {
      LedgerEntryListLedgerEntriesItem item = new LedgerEntryListLedgerEntriesItem();

      JsonObject __ledgerEntryObj = JsonUtil.getJsonObject(jsonObj, "ledger_entry");
      if (__ledgerEntryObj != null) {
        item.ledgerEntry = LedgerEntry.fromJson(__ledgerEntryObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "LedgerEntryListLedgerEntriesItem{" + "ledgerEntry=" + ledgerEntry + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      LedgerEntryListLedgerEntriesItem that = (LedgerEntryListLedgerEntriesItem) o;
      return java.util.Objects.equals(ledgerEntry, that.ledgerEntry);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(ledgerEntry);
    }
  }
}
