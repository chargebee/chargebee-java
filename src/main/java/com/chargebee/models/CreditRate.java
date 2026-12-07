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

public class CreditRate extends Resource<CreditRate> {

    public enum Status {
        ACTIVE,
        ARCHIVED,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    public enum ConversionModel {
        UNIT,
        PACKAGE,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    public enum ChangeOption {
        GRANDFATHERED,
        END_OF_TERM,
        IMMEDIATELY,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    //Constructors
    //============

    public CreditRate(String jsonStr) {
        super(jsonStr);
    }

    public CreditRate(JSONObject jsonObj) {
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

    public Status status() {
        return optEnum("status", Status.class);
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

    public ChangeOption changeOption() {
        return optEnum("change_option", ChangeOption.class);
    }

    public Long effectiveFrom() {
        return optLong("effective_from");
    }

    public Long effectiveTo() {
        return optLong("effective_to");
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

    // Operations
    //===========

    public static CreateCreditRateRequest createCreditRate(String id) {
        String uri = uri("metered_features", nullCheck(id), "create_credit_rate");
        return new CreateCreditRateRequest(Method.POST, uri);
    }

    public static UpdateCreditRateRequest updateCreditRate(String id) {
        String uri = uri("metered_features", nullCheck(id), "update_credit_rate");
        return new UpdateCreditRateRequest(Method.POST, uri);
    }

    public static Request retrieveCreditRate(String id) {
        String uri = uri("metered_features", nullCheck(id), "credit_rate");
        return new Request(Method.GET, uri);
    }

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

    public static ListRequest listCreditRateVersionsForMeteredFeature(String id) {
        String uri = uri("metered_features", nullCheck(id), "credit_rate_versions");
        return new ListRequest(uri);
    }


    // Operation Request Classes
    //==========================

    public static class CreateCreditRateRequest extends Request<CreateCreditRateRequest> {

        private CreateCreditRateRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public CreateCreditRateRequest creditUnitId(String creditUnitId) {
            params.add("credit_unit_id", creditUnitId);
            return this;
        }


        public CreateCreditRateRequest conversionModel(CreditRate.ConversionModel conversionModel) {
            params.add("conversion_model", conversionModel);
            return this;
        }


        public CreateCreditRateRequest packageSize(BigDecimal packageSize) {
            params.addOpt("package_size", packageSize);
            return this;
        }


        public CreateCreditRateRequest creditCost(BigDecimal creditCost) {
            params.add("credit_cost", creditCost);
            return this;
        }


        public CreateCreditRateRequest note(String note) {
            params.addOpt("note", note);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class UpdateCreditRateRequest extends Request<UpdateCreditRateRequest> {

        private UpdateCreditRateRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public UpdateCreditRateRequest changeOption(CreditRate.ChangeOption changeOption) {
            params.add("change_option", changeOption);
            return this;
        }


        public UpdateCreditRateRequest conversionModel(CreditRate.ConversionModel conversionModel) {
            params.addOpt("conversion_model", conversionModel);
            return this;
        }


        public UpdateCreditRateRequest packageSize(BigDecimal packageSize) {
            params.addOpt("package_size", packageSize);
            return this;
        }


        public UpdateCreditRateRequest creditCost(BigDecimal creditCost) {
            params.addOpt("credit_cost", creditCost);
            return this;
        }


        public UpdateCreditRateRequest note(String note) {
            params.addOpt("note", note);
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class SetCreditRateOverrideRequest extends Request<SetCreditRateOverrideRequest> {

        private SetCreditRateOverrideRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public SetCreditRateOverrideRequest subscriptionId(String subscriptionId) {
            params.add("subscription_id", subscriptionId);
            return this;
        }


        public SetCreditRateOverrideRequest conversionModel(CreditRate.ConversionModel conversionModel) {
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

}
