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

public class AllowedValue extends Resource<AllowedValue> {

    //Constructors
    //============

    public AllowedValue(String jsonStr) {
        super(jsonStr);
    }

    public AllowedValue(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String value() {
        return optString("value");
    }

    public String description() {
        return optString("description");
    }

    // Operations
    //===========


}
