package com.chargebee.models;

import com.chargebee.*;
import com.chargebee.internal.*;
import com.chargebee.filters.*;
import com.chargebee.filters.enums.SortOrder;
import com.chargebee.internal.HttpUtil.Method;
import com.chargebee.models.enums.*;
import org.json.*;
import java.io.*;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;

public class CreditRateOverride extends Resource<CreditRateOverride> {

    public enum ConversionModel {
        UNIT,
        PACKAGE,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    //Constructors
    //============

    public CreditRateOverride(String jsonStr) {
        super(jsonStr);
    }

    public CreditRateOverride(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String id() {
        return reqString("id");
    }

    public String meteredFeatureId() {
        return reqString("metered_feature_id");
    }

    public String creditUnitId() {
        return reqString("credit_unit_id");
    }

    public String unit() {
        return optString("unit");
    }

    public ConversionModel conversionModel() {
        return optEnum("conversion_model", ConversionModel.class);
    }

    public BigDecimal packageSize() {
        return optBigDecimal("package_size");
    }

    public BigDecimal creditCost() {
        return optBigDecimal("credit_cost");
    }

    public Long effectiveFrom() {
        return optLong("effective_from");
    }

    public Long version() {
        return optLong("version");
    }

    public Long resourceVersion() {
        return optLong("resource_version");
    }

    public Timestamp updatedAt() {
        return optTimestamp("updated_at");
    }

    public String note() {
        return optString("note");
    }

    public String createdBy() {
        return optString("created_by");
    }

    public Long createdAt() {
        return optLong("created_at");
    }

    public String updatedBy() {
        return optString("updated_by");
    }

    public Boolean deleted() {
        return optBoolean("deleted");
    }

    public String subscriptionId() {
        return reqString("subscription_id");
    }

    public Long creditRateVersion() {
        return optLong("credit_rate_version");
    }

    // Operations
    //===========


}
