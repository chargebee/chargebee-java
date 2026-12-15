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

public class MeterConfiguration extends Resource<MeterConfiguration> {

    public enum Name {
        USAGE_PDF_BREAKDOWN,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    //Constructors
    //============

    public MeterConfiguration(String jsonStr) {
        super(jsonStr);
    }

    public MeterConfiguration(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public Name name() {
        return optEnum("name", Name.class);
    }

    public Timestamp createdAt() {
        return optTimestamp("created_at");
    }

    public Timestamp updatedAt() {
        return optTimestamp("updated_at");
    }

    public JSONObject value() {
        return optJSONObject("value");
    }

    // Operations
    //===========

    public static ListRequest meterConfigurationsForMeteredFeature(String id) {
        String uri = uri("metered_features", nullCheck(id), "meter_configurations");
        return new ListRequest(uri);
    }

    public static UpsertMeterConfigurationsRequest upsertMeterConfigurations(String id) {
        String uri = uri("metered_features", nullCheck(id), "meter_configurations");
        return new UpsertMeterConfigurationsRequest(Method.POST, uri);
    }

    public static RemoveMeterConfigurationsRequest removeMeterConfigurations(String id) {
        String uri = uri("metered_features", nullCheck(id), "meter_configurations/remove");
        return new RemoveMeterConfigurationsRequest(Method.POST, uri);
    }


    // Operation Request Classes
    //==========================

    public static class UpsertMeterConfigurationsRequest extends Request<UpsertMeterConfigurationsRequest> {

        private UpsertMeterConfigurationsRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public UpsertMeterConfigurationsRequest meterConfigurationName(int index, MeterConfiguration.Name meterConfigurationName) {
            params.add("meter_configurations[name][" + index + "]", meterConfigurationName);
            return this;
        }
        public UpsertMeterConfigurationsRequest meterConfigurationValue(int index, JSONObject meterConfigurationValue) {
            params.add("meter_configurations[value][" + index + "]", meterConfigurationValue);
            return this;
        }
        @Override
        public Params params() {
            return params;
        }
    }

    public static class RemoveMeterConfigurationsRequest extends Request<RemoveMeterConfigurationsRequest> {

        private RemoveMeterConfigurationsRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public RemoveMeterConfigurationsRequest meterConfigurationName(int index, MeterConfiguration.Name meterConfigurationName) {
            params.add("meter_configurations[name][" + index + "]", meterConfigurationName);
            return this;
        }
        @Override
        public Params params() {
            return params;
        }
    }

}
