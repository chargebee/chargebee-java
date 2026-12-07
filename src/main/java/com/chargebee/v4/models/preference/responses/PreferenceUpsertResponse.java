package com.chargebee.v4.models.preference.responses;

import java.util.List;

import com.chargebee.v4.models.preference.Preference;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;

/**
 * Immutable response object for PreferenceUpsert operation. Contains the response data from the
 * API.
 */
public final class PreferenceUpsertResponse extends BaseResponse {
  private final List<Preference> list;

  private PreferenceUpsertResponse(Builder builder) {
    super(builder.httpResponse);

    this.list = builder.list;
  }

  /** Parse JSON response into PreferenceUpsertResponse object. */
  public static PreferenceUpsertResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into PreferenceUpsertResponse object with HTTP response. */
  public static PreferenceUpsertResponse fromJson(String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      builder.list(JsonUtil.mapArray(JsonUtil.getJsonArray(jsonObj, "list"), Preference::fromJson));

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse PreferenceUpsertResponse from JSON", e);
    }
  }

  /** Create a new builder for PreferenceUpsertResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for PreferenceUpsertResponse. */
  public static class Builder {

    private List<Preference> list;

    private Response httpResponse;

    private Builder() {}

    public Builder list(List<Preference> list) {
      this.list = list;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public PreferenceUpsertResponse build() {
      return new PreferenceUpsertResponse(this);
    }
  }

  /** Get the list from the response. */
  public List<Preference> getList() {
    return list;
  }

  @Override
  public String toString() {
    return "PreferenceUpsertResponse{" + "list=" + list + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    PreferenceUpsertResponse that = (PreferenceUpsertResponse) o;
    return java.util.Objects.equals(list, that.list);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list);
  }
}
