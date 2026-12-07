package com.chargebee.v4.models.preferenceDefinition.responses;

import com.chargebee.v4.models.preferenceDefinition.PreferenceDefinition;

import com.chargebee.v4.models.BaseResponse;
import com.chargebee.v4.internal.JsonUtil;
import com.google.gson.JsonObject;
import com.chargebee.v4.transport.Response;
import java.util.List;

/**
 * Immutable response object for PreferenceDefinitionListDefinitions operation. Contains the
 * response data from a single resource get operation.
 */
public final class PreferenceDefinitionListDefinitionsResponse extends BaseResponse {
  private final List<PreferenceDefinitionListItem> list;

  private PreferenceDefinitionListDefinitionsResponse(Builder builder) {
    super(builder.httpResponse);

    this.list = builder.list;
  }

  /** Parse JSON response into PreferenceDefinitionListDefinitionsResponse object. */
  public static PreferenceDefinitionListDefinitionsResponse fromJson(String json) {
    return fromJson(json, null);
  }

  /**
   * Parse JSON response into PreferenceDefinitionListDefinitionsResponse object with HTTP response.
   */
  public static PreferenceDefinitionListDefinitionsResponse fromJson(
      String json, Response httpResponse) {
    try {
      JsonObject jsonObj = JsonUtil.parse(json);
      Builder builder = builder();

      builder.list(
          JsonUtil.mapArray(
              JsonUtil.getJsonArray(jsonObj, "list"), PreferenceDefinitionListItem::fromJson));

      builder.httpResponse(httpResponse);
      return builder.build();
    } catch (Exception e) {
      throw new RuntimeException(
          "Failed to parse PreferenceDefinitionListDefinitionsResponse from JSON", e);
    }
  }

  /** Create a new builder for PreferenceDefinitionListDefinitionsResponse. */
  public static Builder builder() {
    return new Builder();
  }

  /** Builder for PreferenceDefinitionListDefinitionsResponse. */
  public static class Builder {

    private List<PreferenceDefinitionListItem> list;

    private Response httpResponse;

    private Builder() {}

    public Builder list(List<PreferenceDefinitionListItem> list) {
      this.list = list;
      return this;
    }

    public Builder httpResponse(Response httpResponse) {
      this.httpResponse = httpResponse;
      return this;
    }

    public PreferenceDefinitionListDefinitionsResponse build() {
      return new PreferenceDefinitionListDefinitionsResponse(this);
    }
  }

  /** Get the list from the response. */
  public List<PreferenceDefinitionListItem> getList() {
    return list;
  }

  @Override
  public String toString() {
    return "PreferenceDefinitionListDefinitionsResponse{" + "list=" + list + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null || getClass() != o.getClass()) return false;

    PreferenceDefinitionListDefinitionsResponse that =
        (PreferenceDefinitionListDefinitionsResponse) o;
    return java.util.Objects.equals(list, that.list);
  }

  @Override
  public int hashCode() {

    return java.util.Objects.hash(list);
  }

  public static class PreferenceDefinitionListItem {
    private PreferenceDefinition preferenceDefinition;

    public PreferenceDefinition getPreferenceDefinition() {
      return preferenceDefinition;
    }

    public static PreferenceDefinitionListItem fromJson(String json) {
      return fromJson(JsonUtil.parse(json));
    }

    public static PreferenceDefinitionListItem fromJson(JsonObject jsonObj) {
      PreferenceDefinitionListItem item = new PreferenceDefinitionListItem();

      JsonObject __preferenceDefinitionObj =
          JsonUtil.getJsonObject(jsonObj, "preference_definition");
      if (__preferenceDefinitionObj != null) {
        item.preferenceDefinition = PreferenceDefinition.fromJson(__preferenceDefinitionObj);
      }

      return item;
    }

    @Override
    public String toString() {
      return "PreferenceDefinitionListItem{" + "preferenceDefinition=" + preferenceDefinition + "}";
    }

    @Override
    public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;

      PreferenceDefinitionListItem that = (PreferenceDefinitionListItem) o;
      return java.util.Objects.equals(preferenceDefinition, that.preferenceDefinition);
    }

    @Override
    public int hashCode() {

      return java.util.Objects.hash(preferenceDefinition);
    }
  }
}
