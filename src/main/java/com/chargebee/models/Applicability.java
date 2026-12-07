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

public class Applicability extends Resource<Applicability> {

    public enum Operator {
        IS,
        IN,
        CONTAINS,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    //Constructors
    //============

    public Applicability(String jsonStr) {
        super(jsonStr);
    }

    public Applicability(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String preference() {
        return optString("preference");
    }

    public Operator operator() {
        return optEnum("operator", Operator.class);
    }

    public List<String> values() {
        return optList("values", String.class);
    }

    // Operations
    //===========


}
