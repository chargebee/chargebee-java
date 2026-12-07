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

public class Preference extends Resource<Preference> {

    public static class Criteria extends Resource<Criteria> {
        public enum Operator {
             IS,IN,
            _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
            java-client version incompatibility. We suggest you to upgrade to the latest version */ 
        }

        public Criteria(JSONObject jsonObj) {
            super(jsonObj);
        }

        public Operand operand() {
            return optEnum("operand", Operand.class);
        }

        public Operator operator() {
            return optEnum("operator", Operator.class);
        }

        public List<String> values() {
            return optList("values", String.class);
        }

    }

    //Constructors
    //============

    public Preference(String jsonStr) {
        super(jsonStr);
    }

    public Preference(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String id() {
        return reqString("id");
    }

    public PreferenceGroup preferenceGroup() {
        return reqEnum("preference_group", PreferenceGroup.class);
    }

    public String value() {
        return reqString("value");
    }

    public Integer level() {
        return optInteger("level");
    }

    public List<Preference.Criteria> criteria() {
        return optList("criteria", Preference.Criteria.class);
    }

    public Boolean allowOverrideInInterface() {
        return optBoolean("allow_override_in_interface");
    }

    public Boolean allowOverrideInApi() {
        return optBoolean("allow_override_in_api");
    }

    public Timestamp modifiedAt() {
        return optTimestamp("modified_at");
    }

    // Operations
    //===========

    public static PreferenceListRequest list() {
        String uri = uri("preferences");
        return new PreferenceListRequest(uri);
    }

    public static UpsertRequest upsert() {
        String uri = uri("preferences");
        return new UpsertRequest(Method.POST, uri);
    }


    // Operation Request Classes
    //==========================

    public static class PreferenceListRequest extends ListRequest<PreferenceListRequest> {

        private PreferenceListRequest(String uri) {
            super(uri);
        }
    
        public EnumFilter<com.chargebee.models.enums.PreferenceGroup, PreferenceListRequest> preferenceGroup() {
            return new EnumFilter<com.chargebee.models.enums.PreferenceGroup, PreferenceListRequest>("preference_group",this);        
        }


        @Override
        public Params params() {
            return params;
        }
    }

    public static class UpsertRequest extends Request<UpsertRequest> {

        private UpsertRequest(Method httpMeth, String uri) {
            super(httpMeth, uri);
        }
    
        public UpsertRequest preferenceId(int index, String preferenceId) {
            params.add("preferences[id][" + index + "]", preferenceId);
            return this;
        }
        public UpsertRequest preferenceValue(int index, String preferenceValue) {
            params.add("preferences[value][" + index + "]", preferenceValue);
            return this;
        }
        public UpsertRequest preferenceAllowOverrideInInterface(int index, Boolean preferenceAllowOverrideInInterface) {
            params.addOpt("preferences[allow_override_in_interface][" + index + "]", preferenceAllowOverrideInInterface);
            return this;
        }
        public UpsertRequest preferenceLevel(int index, Integer preferenceLevel) {
            params.addOpt("preferences[level][" + index + "]", preferenceLevel);
            return this;
        }
        public UpsertRequest preferenceCriteria(int index, JSONArray preferenceCriteria) {
            params.addOpt("preferences[criteria][" + index + "]", preferenceCriteria);
            return this;
        }
        @Override
        public Params params() {
            return params;
        }
    }

}
