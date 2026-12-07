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

public class InvoiceRetryContext extends Resource<InvoiceRetryContext> {

    //Constructors
    //============

    public InvoiceRetryContext(String jsonStr) {
        super(jsonStr);
    }

    public InvoiceRetryContext(JSONObject jsonObj) {
        super(jsonObj);
    }

    // Fields
    //=======

    public String invoiceId() {
        return reqString("invoice_id");
    }

    public String retrySegmentId() {
        return reqString("retry_segment_id");
    }

    public String retrySegmentName() {
        return optString("retry_segment_name");
    }

    public JSONObject retrySettings() {
        return optJSONObject("retry_settings");
    }

    // Operations
    //===========

    public static InvoiceRetryContextListRequest list() {
        String uri = uri("invoice_retry_contexts");
        return new InvoiceRetryContextListRequest(uri);
    }


    // Operation Request Classes
    //==========================

    public static class InvoiceRetryContextListRequest extends ListRequest<InvoiceRetryContextListRequest> {

        private InvoiceRetryContextListRequest(String uri) {
            super(uri);
        }
    
        public EnumFilter<Invoice.DunningStatus, InvoiceRetryContextListRequest> invoiceDunningStatus() {
            return new EnumFilter<Invoice.DunningStatus, InvoiceRetryContextListRequest>("invoice[dunning_status]",this);        
        }


        public StringFilter<InvoiceRetryContextListRequest> invoiceId() {
            return new StringFilter<InvoiceRetryContextListRequest>("invoice_id",this);        
        }


        public StringFilter<InvoiceRetryContextListRequest> retrySegmentId() {
            return new StringFilter<InvoiceRetryContextListRequest>("retry_segment_id",this);        
        }


        @Override
        public Params params() {
            return params;
        }
    }

}
