package com.chargebee.internal;

import com.chargebee.models.*;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;
import java.util.List;
import java.util.ArrayList;

public class ResultBase {

    private JSONObject jsonObj;

    public ResultBase(JSONObject jsonObj) {
        this.jsonObj = jsonObj;
    }


    public AsyncResponseList asyncResponseList() {
        return (AsyncResponseList)get("async_response_list");
    }

    public AsyncResponse asyncResponse() {
        return (AsyncResponse)get("async_response");
    }

    public Subscription subscription() {
        return (Subscription)get("subscription");
    }

    public ContractTerm contractTerm() {
        return (ContractTerm)get("contract_term");
    }

    public Discount discount() {
        return (Discount)get("discount");
    }

    public AdvanceInvoiceSchedule advanceInvoiceSchedule() {
        return (AdvanceInvoiceSchedule)get("advance_invoice_schedule");
    }

    public Customer customer() {
        return (Customer)get("customer");
    }

    public Hierarchy hierarchy() {
        return (Hierarchy)get("hierarchy");
    }

    public Contact contact() {
        return (Contact)get("contact");
    }

    public BusinessEntityTransfer businessEntityTransfer() {
        return (BusinessEntityTransfer)get("business_entity_transfer");
    }

    public Token token() {
        return (Token)get("token");
    }

    public PaymentSource paymentSource() {
        return (PaymentSource)get("payment_source");
    }

    public GatewayPaymentMethodToken gatewayPaymentMethodToken() {
        return (GatewayPaymentMethodToken)get("gateway_payment_method_token");
    }

    public ThirdPartyPaymentMethod thirdPartyPaymentMethod() {
        return (ThirdPartyPaymentMethod)get("third_party_payment_method");
    }

    public VaultedPaymentMethod vaultedPaymentMethod() {
        return (VaultedPaymentMethod)get("vaulted_payment_method");
    }

    public VirtualBankAccount virtualBankAccount() {
        return (VirtualBankAccount)get("virtual_bank_account");
    }

    public Card card() {
        return (Card)get("card");
    }

    public PromotionalCredit promotionalCredit() {
        return (PromotionalCredit)get("promotional_credit");
    }

    public EmailLog emailLog() {
        return (EmailLog)get("email_log");
    }

    public GatewayRequestLog gatewayRequestLog() {
        return (GatewayRequestLog)get("gateway_request_log");
    }

    public GatewayWebhookLog gatewayWebhookLog() {
        return (GatewayWebhookLog)get("gateway_webhook_log");
    }

    public Invoice invoice() {
        return (Invoice)get("invoice");
    }

    public PaymentReferenceNumber paymentReferenceNumber() {
        return (PaymentReferenceNumber)get("payment_reference_number");
    }

    public PaymentSchedule paymentSchedule() {
        return (PaymentSchedule)get("payment_schedule");
    }

    public TaxWithheld taxWithheld() {
        return (TaxWithheld)get("tax_withheld");
    }

    public CreditNote creditNote() {
        return (CreditNote)get("credit_note");
    }

    public UnbilledCharge unbilledCharge() {
        return (UnbilledCharge)get("unbilled_charge");
    }

    public Order order() {
        return (Order)get("order");
    }

    public Gift gift() {
        return (Gift)get("gift");
    }

    public Transaction transaction() {
        return (Transaction)get("transaction");
    }

    public Dispute dispute() {
        return (Dispute)get("dispute");
    }

    public HostedPage hostedPage() {
        return (HostedPage)get("hosted_page");
    }

    public Estimate estimate() {
        return (Estimate)get("estimate");
    }

    public Quote quote() {
        return (Quote)get("quote");
    }

    public QuotedSubscription quotedSubscription() {
        return (QuotedSubscription)get("quoted_subscription");
    }

    public QuotedCharge quotedCharge() {
        return (QuotedCharge)get("quoted_charge");
    }

    public QuotedRamp quotedRamp() {
        return (QuotedRamp)get("quoted_ramp");
    }

    public QuotedDeltaRamp quotedDeltaRamp() {
        return (QuotedDeltaRamp)get("quoted_delta_ramp");
    }

    public BillingConfiguration billingConfiguration() {
        return (BillingConfiguration)get("billing_configuration");
    }

    public QuoteLineGroup quoteLineGroup() {
        return (QuoteLineGroup)get("quote_line_group");
    }

    public QuoteEntitlement quoteEntitlement() {
        return (QuoteEntitlement)get("quote_entitlement");
    }

    public CpqQuoteSignature cpqQuoteSignature() {
        return (CpqQuoteSignature)get("cpq_quote_signature");
    }

    public Plan plan() {
        return (Plan)get("plan");
    }

    public Addon addon() {
        return (Addon)get("addon");
    }

    public Coupon coupon() {
        return (Coupon)get("coupon");
    }

    public CouponSet couponSet() {
        return (CouponSet)get("coupon_set");
    }

    public CouponCode couponCode() {
        return (CouponCode)get("coupon_code");
    }

    public Address address() {
        return (Address)get("address");
    }

    public Usage usage() {
        return (Usage)get("usage");
    }

    public Event event() {
        return (Event)get("event");
    }

    public Comment comment() {
        return (Comment)get("comment");
    }

    public Download download() {
        return (Download)get("download");
    }

    public PortalSession portalSession() {
        return (PortalSession)get("portal_session");
    }

    public SiteMigrationDetail siteMigrationDetail() {
        return (SiteMigrationDetail)get("site_migration_detail");
    }

    public ResourceMigration resourceMigration() {
        return (ResourceMigration)get("resource_migration");
    }

    public TimeMachine timeMachine() {
        return (TimeMachine)get("time_machine");
    }

    public Export export() {
        return (Export)get("export");
    }

    public PaymentIntent paymentIntent() {
        return (PaymentIntent)get("payment_intent");
    }

    public GatewayErrorDetail gatewayErrorDetail() {
        return (GatewayErrorDetail)get("gateway_error_detail");
    }

    public ItemFamily itemFamily() {
        return (ItemFamily)get("item_family");
    }

    public Item item() {
        return (Item)get("item");
    }

    public PriceVariant priceVariant() {
        return (PriceVariant)get("price_variant");
    }

    public Attribute attribute() {
        return (Attribute)get("attribute");
    }

    public ItemPrice itemPrice() {
        return (ItemPrice)get("item_price");
    }

    public AttachedItem attachedItem() {
        return (AttachedItem)get("attached_item");
    }

    public DifferentialPrice differentialPrice() {
        return (DifferentialPrice)get("differential_price");
    }

    public PriceRamp priceRamp() {
        return (PriceRamp)get("price_ramp");
    }

    public RampInterval rampInterval() {
        return (RampInterval)get("ramp_interval");
    }

    public Configuration configuration() {
        return (Configuration)get("configuration");
    }

    public Feature feature() {
        return (Feature)get("feature");
    }

    public ImpactedSubscription impactedSubscription() {
        return (ImpactedSubscription)get("impacted_subscription");
    }

    public ImpactedItem impactedItem() {
        return (ImpactedItem)get("impacted_item");
    }

    public ImpactedItemPrice impactedItemPrice() {
        return (ImpactedItemPrice)get("impacted_item_price");
    }

    public Metadata metadata() {
        return (Metadata)get("metadata");
    }

    public CreditUnit creditUnit() {
        return (CreditUnit)get("credit_unit");
    }

    public SubscriptionEntitlement subscriptionEntitlement() {
        return (SubscriptionEntitlement)get("subscription_entitlement");
    }

    public CustomerEntitlement customerEntitlement() {
        return (CustomerEntitlement)get("customer_entitlement");
    }

    public ItemEntitlement itemEntitlement() {
        return (ItemEntitlement)get("item_entitlement");
    }

    public Entitlement entitlement() {
        return (Entitlement)get("entitlement");
    }

    public InAppSubscription inAppSubscription() {
        return (InAppSubscription)get("in_app_subscription");
    }

    public EntitlementOverride entitlementOverride() {
        return (EntitlementOverride)get("entitlement_override");
    }

    public BusinessEntity businessEntity() {
        return (BusinessEntity)get("business_entity");
    }

    public Purchase purchase() {
        return (Purchase)get("purchase");
    }

    public PaymentVoucher paymentVoucher() {
        return (PaymentVoucher)get("payment_voucher");
    }

    public OrganizationDetail organizationDetail() {
        return (OrganizationDetail)get("organization_detail");
    }

    public Preference preference() {
        return (Preference)get("preference");
    }

    public PreferenceDefinition preferenceDefinition() {
        return (PreferenceDefinition)get("preference_definition");
    }

    public Currency currency() {
        return (Currency)get("currency");
    }

    public Ramp ramp() {
        return (Ramp)get("ramp");
    }

    public PaymentScheduleScheme paymentScheduleScheme() {
        return (PaymentScheduleScheme)get("payment_schedule_scheme");
    }

    public PricingPageSession pricingPageSession() {
        return (PricingPageSession)get("pricing_page_session");
    }

    public OmnichannelSubscriptionItemScheduledChange omnichannelSubscriptionItemScheduledChange() {
        return (OmnichannelSubscriptionItemScheduledChange)get("omnichannel_subscription_item_scheduled_change");
    }

    public OmnichannelSubscriptionItemMetric omnichannelSubscriptionItemMetric() {
        return (OmnichannelSubscriptionItemMetric)get("omnichannel_subscription_item_metric");
    }

    public OmnichannelSubscription omnichannelSubscription() {
        return (OmnichannelSubscription)get("omnichannel_subscription");
    }

    public OmnichannelTransaction omnichannelTransaction() {
        return (OmnichannelTransaction)get("omnichannel_transaction");
    }

    public OmnichannelSubscriptionItem omnichannelSubscriptionItem() {
        return (OmnichannelSubscriptionItem)get("omnichannel_subscription_item");
    }

    public RecordedPurchase recordedPurchase() {
        return (RecordedPurchase)get("recorded_purchase");
    }

    public OmnichannelOneTimeOrder omnichannelOneTimeOrder() {
        return (OmnichannelOneTimeOrder)get("omnichannel_one_time_order");
    }

    public OmnichannelOneTimeOrderItem omnichannelOneTimeOrderItem() {
        return (OmnichannelOneTimeOrderItem)get("omnichannel_one_time_order_item");
    }

    public Rule rule() {
        return (Rule)get("rule");
    }

    public RetrySegment retrySegment() {
        return (RetrySegment)get("retry_segment");
    }

    public InvoiceRetryContext invoiceRetryContext() {
        return (InvoiceRetryContext)get("invoice_retry_context");
    }

    public Meter meter() {
        return (Meter)get("meter");
    }

    public GroupByAttribute groupByAttribute() {
        return (GroupByAttribute)get("group_by_attribute");
    }

    public GroupByRecommendation groupByRecommendation() {
        return (GroupByRecommendation)get("group_by_recommendation");
    }

    public UsageEvent usageEvent() {
        return (UsageEvent)get("usage_event");
    }

    public MeteredFeature meteredFeature() {
        return (MeteredFeature)get("metered_feature");
    }

    public MeterConfiguration meterConfiguration() {
        return (MeterConfiguration)get("meter_configuration");
    }

    public CustomDataSchema customDataSchema() {
        return (CustomDataSchema)get("custom_data_schema");
    }

    public CustomData customData() {
        return (CustomData)get("custom_data");
    }

    public UsageFile usageFile() {
        return (UsageFile)get("usage_file");
    }

    public Einvoice einvoice() {
        return (Einvoice)get("einvoice");
    }

    public PersonalizedOffer personalizedOffer() {
        return (PersonalizedOffer)get("personalized_offer");
    }

    public Brand brand() {
        return (Brand)get("brand");
    }

    public OfferFulfillment offerFulfillment() {
        return (OfferFulfillment)get("offer_fulfillment");
    }

    public OfferEvent offerEvent() {
        return (OfferEvent)get("offer_event");
    }

    public WebhookEndpoint webhookEndpoint() {
        return (WebhookEndpoint)get("webhook_endpoint");
    }

    public BusinessRule businessRule() {
        return (BusinessRule)get("business_rule");
    }

    public ApplyRule applyRule() {
        return (ApplyRule)get("apply_rule");
    }

    public AppliedRule appliedRule() {
        return (AppliedRule)get("applied_rule");
    }

    public BusinessRuleset businessRuleset() {
        return (BusinessRuleset)get("business_ruleset");
    }

    public BusinessRulesetRule businessRulesetRule() {
        return (BusinessRulesetRule)get("business_ruleset_rule");
    }

    public DraftRequest draftRequest() {
        return (DraftRequest)get("draft_request");
    }

    public Citation citation() {
        return (Citation)get("citation");
    }

    public Execution execution() {
        return (Execution)get("execution");
    }

    public UsageSummary usageSummary() {
        return (UsageSummary)get("usage_summary");
    }

    public UsageCharge usageCharge() {
        return (UsageCharge)get("usage_charge");
    }

    public Alert alert() {
        return (Alert)get("alert");
    }

    public FilterCondition filterCondition() {
        return (FilterCondition)get("filter_condition");
    }

    public AlertStatus alertStatus() {
        return (AlertStatus)get("alert_status");
    }

    public CollectionsPaymentPromise collectionsPaymentPromise() {
        return (CollectionsPaymentPromise)get("collections_payment_promise");
    }

    public CollectionsDispute collectionsDispute() {
        return (CollectionsDispute)get("collections_dispute");
    }

    public CollectionsReminderSequence collectionsReminderSequence() {
        return (CollectionsReminderSequence)get("collections_reminder_sequence");
    }

    public EmailConversation emailConversation() {
        return (EmailConversation)get("email_conversation");
    }

    public EmailMessage emailMessage() {
        return (EmailMessage)get("email_message");
    }

    public PrivateNote privateNote() {
        return (PrivateNote)get("private_note");
    }

    public EmailAttachment emailAttachment() {
        return (EmailAttachment)get("email_attachment");
    }

    public CreditRate creditRate() {
        return (CreditRate)get("credit_rate");
    }

    public CreditRateOverride creditRateOverride() {
        return (CreditRateOverride)get("credit_rate_override");
    }

    public SubscriptionCreditRate subscriptionCreditRate() {
        return (SubscriptionCreditRate)get("subscription_credit_rate");
    }

    public LedgerAccountBalance ledgerAccountBalance() {
        return (LedgerAccountBalance)get("ledger_account_balance");
    }

    public LedgerOperation ledgerOperation() {
        return (LedgerOperation)get("ledger_operation");
    }

    public BillingMetadata billingMetadata() {
        return (BillingMetadata)get("billing_metadata");
    }

    public GrantBlock grantBlock() {
        return (GrantBlock)get("grant_block");
    }

    public LedgerEntry ledgerEntry() {
        return (LedgerEntry)get("ledger_entry");
    }

    public PromotionalGrant promotionalGrant() {
        return (PromotionalGrant)get("promotional_grant");
    }

    public ImpactedCustomer impactedCustomer() {
        return (ImpactedCustomer)get("impacted_customer");
    }

    public SubscriptionEntitlementsUpdatedDetail subscriptionEntitlementsUpdatedDetail() {
        return (SubscriptionEntitlementsUpdatedDetail)get("subscription_entitlements_updated_detail");
    }

    public SubscriptionEntitlementsCreatedDetail subscriptionEntitlementsCreatedDetail() {
        return (SubscriptionEntitlementsCreatedDetail)get("subscription_entitlements_created_detail");
    }

    public List<AdvanceInvoiceSchedule> advanceInvoiceSchedules() {
        return (List<AdvanceInvoiceSchedule>) getList("advance_invoice_schedules", "advance_invoice_schedule");
    }

    public List<Hierarchy> hierarchies() {
        return (List<Hierarchy>) getList("hierarchies", "hierarchy");
    }

    public List<EmailLog> emailLogs() {
        return (List<EmailLog>) getList("email_logs", "email_log");
    }

    public List<Invoice> invoices() {
        return (List<Invoice>) getList("invoices", "invoice");
    }

    public List<PaymentSchedule> paymentSchedules() {
        return (List<PaymentSchedule>) getList("payment_schedules", "payment_schedule");
    }

    public List<CreditNote> creditNotes() {
        return (List<CreditNote>) getList("credit_notes", "credit_note");
    }

    public List<UnbilledCharge> unbilledCharges() {
        return (List<UnbilledCharge>) getList("unbilled_charges", "unbilled_charge");
    }

    public List<Download> downloads() {
        return (List<Download>) getList("downloads", "download");
    }

    public List<Configuration> configurations() {
        return (List<Configuration>) getList("configurations", "configuration");
    }

    public List<InAppSubscription> inAppSubscriptions() {
        return (List<InAppSubscription>) getList("in_app_subscriptions", "in_app_subscription");
    }

    public List<PersonalizedOffer> personalizedOffers() {
        return (List<PersonalizedOffer>) getList("personalized_offers", "personalized_offer");
    }

    public List<CollectionsPaymentPromise> collectionsPaymentPromises() {
        return (List<CollectionsPaymentPromise>) getList("collections_payment_promises", "collections_payment_promise");
    }

    public List<LedgerOperation> ledgerOperations() {
        return (List<LedgerOperation>) getList("ledger_operations", "ledger_operation");
    }

    public List<GrantBlock> grantBlocks() {
        return (List<GrantBlock>) getList("grant_blocks", "grant_block");
    }

    public List<LedgerEntry> ledgerEntries() {
        return (List<LedgerEntry>) getList("ledger_entries", "ledger_entry");
    }


    private List<? extends Resource> getList(String pluralName, String singularName) {
        JSONArray listModels = jsonObj.optJSONArray(pluralName);
        if (listModels == null) {
            return null;
        }
        try {
            List<Resource> list = new ArrayList<Resource>();
            for (int i = 0; i < listModels.length(); i++) {
                JSONObject modelJson = listModels.getJSONObject(i);
                list.add(_get(singularName, modelJson));
            }
            return list;
        } catch (JSONException jsonExp) {
            throw new RuntimeException(jsonExp);
        }
    }

    private Resource get(String key) {
        JSONObject modelJson = jsonObj.optJSONObject(key);
        return _get(key, modelJson);
    }

    private Resource _get(String key, JSONObject modelJson) {
        if(modelJson == null) {
            return null;
        }
        Class<Resource> modelClaz = ClazzUtil.getClaz(key);
        return ClazzUtil.createInstance(modelClaz, modelJson);
    }

    public JSONObject jsonObj(){
        return jsonObj;
    }

    @Override
    public String toString() {
        try {
            if(jsonObj == null){
                return null;
            }
            return jsonObj.toString(2);
        } catch (JSONException ex) {
            throw new RuntimeException(ex);
        }
    }


}
