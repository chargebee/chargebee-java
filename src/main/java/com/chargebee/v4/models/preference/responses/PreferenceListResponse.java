package com.chargebee.v4.models.preference.responses;

import com.chargebee.v4.models.preference.Preference;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import java.util.List;

/**
 * Immutable response object for PreferenceList operation. Contains the response data from a single
 * resource get operation.
 */
public final class PreferenceListResponse extends BaseResponse {
  private final List<PreferenceListItem> list;

  private PreferenceListResponse(Builder builder) {
    super(builder.httpResponse);

    this.list = builder.list;
  }

  /** Parse JSON response into PreferenceListResponse object. */
  public static PreferenceListResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /** Parse JSON response into PreferenceListResponse object with HTTP response. */
  public static PreferenceListResponse fromJson(String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      builder.list(
          JsonUtil.mapArray(JsonUtil.getJsonArray(jsonObj, "list"), PreferenceListItem::fromJson));

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException("Failed to parse PreferenceListResponse from JSON", e);
    }
  }

  /** Create a new builder for PreferenceListResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for PreferenceListResponse. */
  public static class Builder {

    private List<PreferenceListItem> list;

    private Response httpResponse;

    private Builder() {}

    public Builder list(List<PreferenceListItem> list) {
      this.list = list;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public PreferenceListResponse build() {
      return new PreferenceListResponse(this);
    }
  }

  /** Get the list from the response. */
  public List<PreferenceListItem> getList() {
    return list;
  }

  @Override
  public String toString() {
    return "PreferenceListResponse{" + "list=" + list + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    PreferenceListResponse that = (PreferenceListResponse) o;
    return java.util.Objects.equals(list, that.list);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list);
  }

  public static class PreferenceListItem {
    private Preference preference;

    public Preference getPreference() {
      return preference;
    }

    public static PreferenceListItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static PreferenceListItem fromJson(JsonObject jsonObj) {
      PreferenceListItem item = new PreferenceListItem();

      JsonObject __preferenceObj = JsonUtil.getJsonObject(jsonObj, "preference");
      if (__preferenceObj != null) {
        item.preference = Preference.fromJson(__preferenceObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "PreferenceListItem{" + "preference=" + preference + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      PreferenceListItem that = (PreferenceListItem) o;
      return java.util.Objects.equals(preference, that.preference);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(preference);
    }
  }
}
