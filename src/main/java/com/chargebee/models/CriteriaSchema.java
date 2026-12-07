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

public class CriteriaSchema extends Resource<CriteriaSchema> {

    //Constructors
    //============

    public CriteriaSchema(String jsonStr) {
        super(jsonStr);
    }

    public CriteriaSchema(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public Operand operand() {
        return optEnum("operand", Operand.class);
    }

    public List<com.chargebee.models.enums.AllowedOperator> allowedOperator() {
        return optList("allowed_operator", com.chargebee.models.enums.AllowedOperator.class);
    }

    public CriteriaValueSchema valueSchema() {
        return optSubResource("value_schema", CriteriaValueSchema.class);
    }

    // Operations
    //===========


}
