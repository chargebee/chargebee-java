package com.chargebee.v4.models.export.responses;

import com.chargebee.v4.models.export.Export;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;

/**
 * Immutable response object for ExportFeatures operation. Contains the response data from the API.
 */
public final class ExportFeaturesResponse extends BaseResponse {
  private final Export export;

  private ExportFeaturesResponse(Builder builder) {
    super(builder.httpResponse);

    this.export = builder.export;
  }

  /** Parse JSON response into ExportFeaturesResponse object. */
  public static ExportFeaturesResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into ExportFeaturesResponse object with HTTP response. */
  public static ExportFeaturesResponse fromJson(String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      JsonObject __exportObj = JsonUtil.getJsonObject(jsonObj, "export");
      if (__exportObj != null) {
        builder.export(Export.fromJson(__exportObj));
      }

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse ExportFeaturesResponse from JSON", e);
    }
  }

  /** Create a new builder for ExportFeaturesResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for ExportFeaturesResponse. */
  public static class Builder {

    private Export export;

    private Response httpResponse;

    private Builder() {}

    public Builder export(Export export) {
      this.export = export;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public ExportFeaturesResponse build() {
      return new ExportFeaturesResponse(this);
    }
  }

  /** Get the export from the response. */
  public Export getExport() {
    return export;
  }

  @Override
  public String toString() {
    return "ExportFeaturesResponse{" + "export=" + export + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    ExportFeaturesResponse that = (ExportFeaturesResponse) o;
    return java.util.Objects.equals(export, that.export);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(export);
  }
}
