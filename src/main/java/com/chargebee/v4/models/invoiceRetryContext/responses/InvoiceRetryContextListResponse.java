package com.chargebee.v4.models.invoiceRetryContext.responses;

import java.util.List;

import com.chargebee.v4.models.invoice.Invoice;

import com.chargebee.v4.models.invoiceRetryContext.InvoiceRetryContext;

import com.chargebee.v4.exceptions.ChargebeeException;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import com.chargebee.v4.services.InvoiceRetryContextService;
import com.chargebee.v4.models.invoiceRetryContext.params.InvoiceRetryContextListParams;

/**
 * Immutable response object for InvoiceRetryContextList operation. Contains paginated list data.
 */
public final class InvoiceRetryContextListResponse {

  private final List<InvoiceRetryContextListItem> list;

  private final String nextOffset;

  private final InvoiceRetryContextService service;
  private final InvoiceRetryContextListParams originalParams;
  private final Response httpResponse;

  private InvoiceRetryContextListResponse(
      List<InvoiceRetryContextListItem> list,
      String nextOffset,
      InvoiceRetryContextService service,
      InvoiceRetryContextListParams originalParams,
      Response httpResponse) {

    this.list = list;

    this.nextOffset = nextOffset;

    this.service = service;
    this.originalParams = originalParams;
    this.httpResponse = httpResponse;
  }

  /**
   * Parse JSON response into InvoiceRetryContextListResponse object (no service context). Use this
   * when you only need to read a single page (no nextPage()).
   */
  public static InvoiceRetryContextListResponse fromJson(String json) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<InvoiceRetryContextListItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"), InvoiceRetryContextListItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new InvoiceRetryContextListResponse(list, nextOffset, null, null, null);
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse InvoiceRetryContextListResponse from JSON", e);
    }
  }

  /**
   * Parse JSON response into InvoiceRetryContextListResponse object with service context for
   * pagination (enables nextPage()).
   */
  public static InvoiceRetryContextListResponse fromJson(
      String json,
      InvoiceRetryContextService service,
      InvoiceRetryContextListParams originalParams,
      Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);

      List<InvoiceRetryContextListItem> list =
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"), InvoiceRetryContextListItem::fromJson);

      String nextOffset = JsonUtil.getString(jsonObj, "next_offset");

      return new InvoiceRetryContextListResponse(
          list, nextOffset, service, originalParams, httpResponse);
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse InvoiceRetryContextListResponse from JSON", e);
    }
  }

  /** Get the list from the response. */
  public List<InvoiceRetryContextListItem> getList() {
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
  public InvoiceRetryContextListResponse nextPage() throws ChargebeeException {
    if (!hasNextPage()) {
      throw new IllegalStateException("No more pages available");
    }
    if (service == null) {
      throw new UnsupportedOperationException(
          "nextPage() requires service context. Use fromJson(json, service, originalParams, httpResponse).");
    }

    InvoiceRetryContextListParams nextParams =
        (originalParams != null
                ? originalParams.toBuilder()
                : InvoiceRetryContextListParams.builder())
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
    return "InvoiceRetryContextListResponse{" + "list=" + list + ", nextOffset=" + nextOffset + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    InvoiceRetryContextListResponse that = (InvoiceRetryContextListResponse) o;
    return java.util.Objects.equals(list, that.list)
        && java.util.Objects.equals(nextOffset, that.nextOffset);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list, nextOffset);
  }

  public static class InvoiceRetryContextListItem {

    private Invoice invoice;

    private InvoiceRetryContext invoiceRetryContext;

    public Invoice getInvoice() {
      return invoice;
    }

    public InvoiceRetryContext getInvoiceRetryContext() {
      return invoiceRetryContext;
    }

    public static InvoiceRetryContextListItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static InvoiceRetryContextListItem fromJson(JsonObject jsonObj) {
      InvoiceRetryContextListItem item = new InvoiceRetryContextListItem();

      JsonObject __invoiceObj = JsonUtil.getJsonObject(jsonObj, "invoice");
      if (__invoiceObj != null) {
        item.invoice = Invoice.fromJson(__invoiceObj);
      }

      JsonObject __invoiceRetryContextObj =
          JsonUtil.getJsonObject(jsonObj, "invoice_retry_context");
      if (__invoiceRetryContextObj != null) {
        item.invoiceRetryContext = InvoiceRetryContext.fromJson(__invoiceRetryContextObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "InvoiceRetryContextListItem{"
          + "invoice="
          + invoice
          + ", invoiceRetryContext="
          + invoiceRetryContext
          + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      InvoiceRetryContextListItem that = (InvoiceRetryContextListItem) o;
      return java.util.Objects.equals(invoice, that.invoice)
          && java.util.Objects.equals(invoiceRetryContext, that.invoiceRetryContext);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(invoice, invoiceRetryContext);
    }
  }
}
