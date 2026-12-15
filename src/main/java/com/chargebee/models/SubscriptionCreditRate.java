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

public class SubscriptionCreditRate extends Resource<SubscriptionCreditRate> {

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

    public enum VersionStatus {
        SCHEDULED,
        CURRENT,
        SUPERSEDED,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    public static class ScheduledCreditRate extends Resource<ScheduledCreditRate> {
        public enum Status {
             ACTIVE,ARCHIVED,
            _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
            java-client version incompatibility. We suggest you to upgrade to the latest version */ 
        }

        public enum ConversionModel {
             UNIT,PACKAGE,
            _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
            java-client version incompatibility. We suggest you to upgrade to the latest version */ 
        }

        public enum ChangeOption {
             GRANDFATHERED,END_OF_TERM,IMMEDIATELY,
            _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
            java-client version incompatibility. We suggest you to upgrade to the latest version */ 
        }

        public ScheduledCreditRate(JSONObject jsonObj) {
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

    public SubscriptionCreditRate(String jsonStr) {
        super(jsonStr);
    }

    public SubscriptionCreditRate(JSONObject jsonObj) {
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

    public String subscriptionId() {
        return reqString("subscription_id");
    }

    public Boolean isOverridden() {
        return optBoolean("is_overridden");
    }

    public Long creditRateVersion() {
        return optLong("credit_rate_version");
    }

    public VersionStatus versionStatus() {
        return optEnum("version_status", VersionStatus.class);
    }

    public SubscriptionCreditRate.ScheduledCreditRate scheduledCreditRate() {
        return optSubResource("scheduled_credit_rate", SubscriptionCreditRate.ScheduledCreditRate.class);
    }

    public SubscriptionCreditRate.ScheduledOverride scheduledOverride() {
        return optSubResource("scheduled_override", SubscriptionCreditRate.ScheduledOverride.class);
    }

    // Operations
    //===========

    public static SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest listSubscriptionCreditRatesForSubscription(String id) {
        String uri = uri("subscriptions", nullCheck(id), "credit_rates");
        return new SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest(uri);
    }


    // Operation Request Classes
    //==========================

    public static class SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest extends ListRequest<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest> {

        private SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest(String uri) {
            super(uri);
        }
    
        public StringFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest> meteredFeatureId() {
            return new StringFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest>("metered_feature_id",this).supportsMultiOperators(true);        
        }


        public StringFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest> creditUnitId() {
            return new StringFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest>("credit_unit_id",this);        
        }


        public EnumFilter<SubscriptionCreditRate.Status, SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest> status() {
            return new EnumFilter<SubscriptionCreditRate.Status, SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest>("status",this);        
        }


        public BooleanFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest> isOverridden() {
            return new BooleanFilter<SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest>("is_overridden",this);        
        }


        public SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest sortByEffectiveFrom(SortOrder order) {
            params.addOpt("sort_by["+order.name().toLowerCase()+"]","effective_from");
            return this;
        }
        public SubscriptionCreditRateListSubscriptionCreditRatesForSubscriptionRequest sortByUpdatedAt(SortOrder order) {
            params.addOpt("sort_by["+order.name().toLowerCase()+"]","updated_at");
            return this;
        }


        @Override
        public Params params() {
            return params;
        }
    }

}
