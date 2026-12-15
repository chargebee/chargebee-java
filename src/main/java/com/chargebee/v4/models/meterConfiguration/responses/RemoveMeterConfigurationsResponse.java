package com.chargebee.v4.models.meterConfiguration.responses;

import com.chargebee.v4.models.meterConfiguration.MeterConfiguration;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;

/**
 * Immutable response object for RemoveMeterConfigurations operation. Contains the response data
 * from the API.
 */
public final class RemoveMeterConfigurationsResponse extends BaseResponse {
  private final MeterConfiguration meterConfiguration;

  private RemoveMeterConfigurationsResponse(Builder builder) {
    super(builder.httpResponse);

    this.meterConfiguration = builder.meterConfiguration;
  }

  /** Parse JSON response into RemoveMeterConfigurationsResponse object. */
  public static RemoveMeterConfigurationsResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into RemoveMeterConfigurationsResponse object with HTTP response. */
  public static RemoveMeterConfigurationsResponse fromJson(String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      JsonObject __meterConfigurationObj = JsonUtil.getJsonObject(jsonObj, "meter_configuration");
      if (__meterConfigurationObj != null) {
        builder.meterConfiguration(MeterConfiguration.fromJson(__meterConfigurationObj));
      }

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse RemoveMeterConfigurationsResponse from JSON", e);
    }
  }

  /** Create a new builder for RemoveMeterConfigurationsResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for RemoveMeterConfigurationsResponse. */
  public static class Builder {

    private MeterConfiguration meterConfiguration;

    private Response httpResponse;

    private Builder() {}

    public Builder meterConfiguration(MeterConfiguration meterConfiguration) {
      this.meterConfiguration = meterConfiguration;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public RemoveMeterConfigurationsResponse build() {
      return new RemoveMeterConfigurationsResponse(this);
    }
  }

  /** Get the meterConfiguration from the response. */
  public MeterConfiguration getMeterConfiguration() {
    return meterConfiguration;
  }

  @Override
  public String toString() {
    return "RemoveMeterConfigurationsResponse{" + "meterConfiguration=" + meterConfiguration + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    RemoveMeterConfigurationsResponse that = (RemoveMeterConfigurationsResponse) o;
    return java.util.Objects.equals(meterConfiguration, that.meterConfiguration);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(meterConfiguration);
  }
}
