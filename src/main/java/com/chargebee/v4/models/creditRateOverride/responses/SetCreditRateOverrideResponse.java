package com.chargebee.v4.models.creditRateOverride.responses;

import com.chargebee.v4.models.creditRateOverride.CreditRateOverride;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;

/**
 * Immutable response object for SetCreditRateOverride operation. Contains the response data from
 * the API.
 */
public final class SetCreditRateOverrideResponse extends BaseResponse {
  private final CreditRateOverride creditRateOverride;

  private SetCreditRateOverrideResponse(Builder builder) {
    super(builder.httpResponse);

    this.creditRateOverride = builder.creditRateOverride;
  }

  /** Parse JSON response into SetCreditRateOverrideResponse object. */
  public static SetCreditRateOverrideResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into SetCreditRateOverrideResponse object with HTTP response. */
  public static SetCreditRateOverrideResponse fromJson(String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      JsonObject __creditRateOverrideObj = JsonUtil.getJsonObject(jsonObj, "credit_rate_override");
      if (__creditRateOverrideObj != null) {
        builder.creditRateOverride(CreditRateOverride.fromJson(__creditRateOverrideObj));
      }

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse SetCreditRateOverrideResponse from JSON", e);
    }
  }

  /** Create a new builder for SetCreditRateOverrideResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for SetCreditRateOverrideResponse. */
  public static class Builder {

    private CreditRateOverride creditRateOverride;

    private Response httpResponse;

    private Builder() {}

    public Builder creditRateOverride(CreditRateOverride creditRateOverride) {
      this.creditRateOverride = creditRateOverride;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public SetCreditRateOverrideResponse build() {
      return new SetCreditRateOverrideResponse(this);
    }
  }

  /** Get the creditRateOverride from the response. */
  public CreditRateOverride getCreditRateOverride() {
    return creditRateOverride;
  }

  @Override
  public String toString() {
    return "SetCreditRateOverrideResponse{" + "creditRateOverride=" + creditRateOverride + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    SetCreditRateOverrideResponse that = (SetCreditRateOverrideResponse) o;
    return java.util.Objects.equals(creditRateOverride, that.creditRateOverride);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(creditRateOverride);
  }
}
