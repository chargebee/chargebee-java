package com.chargebee.models;

import com.chargebee.*;
import com.chargebee.internal.*;
import com.chargebee.filters.*;
import com.chargebee.filters.enums.SortOrder;
import com.chargebee.internal.HttpUtil.Method;
import com.chargebee.models.enums.*;
import org.json.*;
import java.io.*;
import java.sql.Timestamp;
import java.util.*;

public class RetrySegment extends Resource<RetrySegment> {

    //Constructors
    //============

    public RetrySegment(String jsonStr) {
        super(jsonStr);
    }

    public RetrySegment(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String id() {
        return reqString("id");
    }

    public String name() {
        return optString("name");
    }

    public RetryType retryType() {
        return optEnum("retry_type", RetryType.class);
    }

    public Boolean enabled() {
        return reqBoolean("enabled");
    }

    public Integer priority() {
        return optInteger("priority");
    }

    public JSONObject criteria() {
        return optJSONObject("criteria");
    }

    public JSONObject retrySettings() {
        return optJSONObject("retry_settings");
    }

    // Operations
    //===========

    public static Request retrieve(String id) {
        String uri = uri("retry_segments", nullCheck(id));
        return new Request(Method.GET, uri);
    }

    public static ListRequest list() {
        String uri = uri("retry_segments");
        return new ListRequest(uri);
    }


}
