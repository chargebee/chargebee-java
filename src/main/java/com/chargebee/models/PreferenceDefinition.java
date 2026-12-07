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

public class PreferenceDefinition extends Resource<PreferenceDefinition> {

    public enum ApplicabilityOperator {
        AND,
        OR,
        _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
        java-client version incompatibility. We suggest you to upgrade to the latest version */
    }

    //Constructors
    //============

    public PreferenceDefinition(String jsonStr) {
        super(jsonStr);
    }

    public PreferenceDefinition(JSONObject jsonObj) {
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

    public String mainGroup() {
        return reqString("main_group");
    }

    public String subGroup() {
        return reqString("sub_group");
    }

    public String description() {
        return reqString("description");
    }

    @Deprecated
    public String docLink() {
        return optString("doc_link");
    }

    public AccessMode accessMode() {
        return reqEnum("access_mode", AccessMode.class);
    }

    public Boolean overridableInInterface() {
        return reqBoolean("overridable_in_interface");
    }

    public Boolean overridableInApi() {
        return reqBoolean("overridable_in_api");
    }

    public ApplicabilityOperator applicabilityOperator() {
        return optEnum("applicability_operator", ApplicabilityOperator.class);
    }

    @Deprecated
    public Boolean isNamespace() {
        return optBoolean("is_namespace");
    }

    @Deprecated
    public String keyInternalName() {
        return optString("key_internal_name");
    }

    public List<Applicability> applicability() {
        return optList("applicability", Applicability.class);
    }

    public ValueSchema valueSchema() {
        return optSubResource("value_schema", ValueSchema.class);
    }

    public List<CriteriaSchema> criteriaSchema() {
        return optList("criteria_schema", CriteriaSchema.class);
    }

    // Operations
    //===========

    public static PreferenceDefinitionListDefinitionsRequest listDefinitions() {
        String uri = uri("preferences", "definitions");
        return new PreferenceDefinitionListDefinitionsRequest(uri);
    }


    // Operation Request Classes
    //==========================

    public static class PreferenceDefinitionListDefinitionsRequest extends ListRequest<PreferenceDefinitionListDefinitionsRequest> {

        private PreferenceDefinitionListDefinitionsRequest(String uri) {
            super(uri);
        }
    
        public EnumFilter<com.chargebee.models.enums.PreferenceGroup, PreferenceDefinitionListDefinitionsRequest> preferenceGroup() {
            return new EnumFilter<com.chargebee.models.enums.PreferenceGroup, PreferenceDefinitionListDefinitionsRequest>("preference_group",this);        
        }


        @Override
        public Params params() {
            return params;
        }
    }

}
