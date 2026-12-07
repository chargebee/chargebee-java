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

public class CriteriaValueSchema extends Resource<CriteriaValueSchema> {

    //Constructors
    //============

    public CriteriaValueSchema(String jsonStr) {
        super(jsonStr);
    }

    public CriteriaValueSchema(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public Type type() {
        return optEnum("type", Type.class);
    }

    public Long minValue() {
        return optLong("min_value");
    }

    public Long maxValue() {
        return optLong("max_value");
    }

    public Integer minChars() {
        return optInteger("min_chars");
    }

    public Integer maxChars() {
        return optInteger("max_chars");
    }

    public Integer minSize() {
        return optInteger("min_size");
    }

    public Integer maxSize() {
        return optInteger("max_size");
    }

    public List<AllowedValue> allowedValues() {
        return optList("allowed_values", AllowedValue.class);
    }

    public Item items() {
        return optSubResource("items", Item.class);
    }

    // Operations
    //===========


}
