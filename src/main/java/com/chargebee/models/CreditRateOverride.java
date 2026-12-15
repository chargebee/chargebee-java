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

    public enum VersionStatus {
        SCHEDULED,
        CURRENT,
        SUPERSEDED,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    public static class ScheduledOverride extends Resource<ScheduledOverride> {
        public enum ConversionModel {
             UNIT,PACKAGE,
            _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
            java-client version incompatibility. We suggest you to upgrade to the latest version */ 
        }

        public ScheduledOverride(JSONObject jsonObj) {
            super(jsonObj);
        }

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

    public VersionStatus versionStatus() {
        return optEnum("version_status", VersionStatus.class);
    }

    public CreditRateOverride.ScheduledOverride scheduledOverride() {
        return optSubResource("scheduled_override", CreditRateOverride.ScheduledOverride.class);
    }

    // Operations
    //===========

    public static SetCreditRateOverrideRequest setCreditRateOverride(String id) {
        String uri = uri("metered_features", nullCheck(id), "set_credit_rate_override");
        return new SetCreditRateOverrideRequest(Method.POST, uri);
    }

    public static RetrieveCreditRateOverrideRequest retrieveCreditRateOverride(String id) {
        String uri = uri("metered_features", nullCheck(id), "credit_rate_override");
        return new RetrieveCreditRateOverrideRequest(Method.GET, uri);
    }

    public static RemoveCreditRateOverrideRequest removeCreditRateOverride(String id) {
        String uri = uri("metered_features", nullCheck(id), "remove_credit_rate_override");
        return new RemoveCreditRateOverrideRequest(Method.POST, uri);
    }

    public static CancelScheduledCreditRateOverrideChangeRequest cancelScheduledCreditRateOverrideChange(String id) {
        String uri = uri("metered_features", nullCheck(id), "cancel_scheduled_credit_rate_override_change");
        return new CancelScheduledCreditRateOverrideChangeRequest(Method.POST, uri);
    }


    // Operation Request Classes
    //==========================

    public static class SetCreditRateOverrideRequest extends Request<SetCreditRateOverrideRequest> {

        private SetCreditRateOverrideRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public SetCreditRateOverrideRequest subscriptionId(String subscriptionId) {
            params.add("subscription_id", subscriptionId);
            return this;
        }


        public SetCreditRateOverrideRequest conversionModel(CreditRateOverride.ConversionModel conversionModel) {
            params.add("conversion_model", conversionModel);
            return this;
        }


        public SetCreditRateOverrideRequest packageSize(BigDecimal packageSize) {
            params.addOpt("package_size", packageSize);
            return this;
        }


        public SetCreditRateOverrideRequest creditCost(BigDecimal creditCost) {
            params.add("credit_cost", creditCost);
            return this;
        }


        public SetCreditRateOverrideRequest effectiveFrom(Long effectiveFrom) {
            params.addOpt("effective_from", effectiveFrom);
            return this;
        }


        public SetCreditRateOverrideRequest note(String note) {
            params.addOpt("note", note);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class RetrieveCreditRateOverrideRequest extends Request<RetrieveCreditRateOverrideRequest> {

        private RetrieveCreditRateOverrideRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public RetrieveCreditRateOverrideRequest subscriptionId(String subscriptionId) {
            params.add("subscription_id", subscriptionId);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class RemoveCreditRateOverrideRequest extends Request<RemoveCreditRateOverrideRequest> {

        private RemoveCreditRateOverrideRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public RemoveCreditRateOverrideRequest subscriptionId(String subscriptionId) {
            params.add("subscription_id", subscriptionId);
            return this;
        }


        public RemoveCreditRateOverrideRequest note(String note) {
            params.addOpt("note", note);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class CancelScheduledCreditRateOverrideChangeRequest extends Request<CancelScheduledCreditRateOverrideChangeRequest> {

        private CancelScheduledCreditRateOverrideChangeRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public CancelScheduledCreditRateOverrideChangeRequest subscriptionId(String subscriptionId) {
            params.add("subscription_id", subscriptionId);
            return this;
        }


        public CancelScheduledCreditRateOverrideChangeRequest version(Long version) {
            params.add("version", version);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

}
