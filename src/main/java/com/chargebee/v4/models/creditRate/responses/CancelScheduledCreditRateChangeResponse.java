package com.chargebee.v4.models.creditRate.responses;

import com.chargebee.v4.models.creditRate.CreditRate;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;

/**
 * Immutable response object for CancelScheduledCreditRateChange operation. Contains the response
 * data from the API.
 */
public final class CancelScheduledCreditRateChangeResponse extends BaseResponse {
  private final CreditRate creditRate;

  private CancelScheduledCreditRateChangeResponse(Builder builder) {
    super(builder.httpResponse);

    this.creditRate = builder.creditRate;
  }

  /** Parse JSON response into CancelScheduledCreditRateChangeResponse object. */
  public static CancelScheduledCreditRateChangeResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into CancelScheduledCreditRateChangeResponse object with HTTP response. */
  public static CancelScheduledCreditRateChangeResponse fromJson(
      String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      JsonObject __creditRateObj = JsonUtil.getJsonObject(jsonObj, "credit_rate");
      if (__creditRateObj != null) {
        builder.creditRate(CreditRate.fromJson(__creditRateObj));
      }

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse CancelScheduledCreditRateChangeResponse from JSON", e);
    }
  }

  /** Create a new builder for CancelScheduledCreditRateChangeResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for CancelScheduledCreditRateChangeResponse. */
  public static class Builder {

    private CreditRate creditRate;

    private Response httpResponse;

    private Builder() {}

    public Builder creditRate(CreditRate creditRate) {
      this.creditRate = creditRate;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public CancelScheduledCreditRateChangeResponse build() {
      return new CancelScheduledCreditRateChangeResponse(this);
    }
  }

  /** Get the creditRate from the response. */
  public CreditRate getCreditRate() {
    return creditRate;
  }

  @Override
  public String toString() {
    return "CancelScheduledCreditRateChangeResponse{" + "creditRate=" + creditRate + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    CancelScheduledCreditRateChangeResponse that = (CancelScheduledCreditRateChangeResponse) o;
    return java.util.Objects.equals(creditRate, that.creditRate);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(creditRate);
  }
}
