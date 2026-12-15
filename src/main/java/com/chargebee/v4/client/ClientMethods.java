package com.chargebee.v4.client;

import com.chargebee.v4.services.GiftService;

import com.chargebee.v4.services.CsvTaxRuleService;

import com.chargebee.v4.services.UsageService;

import com.chargebee.v4.services.BusinessEntityService;

import com.chargebee.v4.services.OfferEventService;

import com.chargebee.v4.services.PromotionalGrantService;

import com.chargebee.v4.services.Pc2MigrationService;

import com.chargebee.v4.services.SubscriptionCreditRateService;

import com.chargebee.v4.services.LedgerAccountBalanceService;

import com.chargebee.v4.services.QuoteService;

import com.chargebee.v4.services.MeterConfigurationService;

import com.chargebee.v4.services.EstimateService;

import com.chargebee.v4.services.PaymentSourceService;

import com.chargebee.v4.services.PlanService;

import com.chargebee.v4.services.OrderService;

import com.chargebee.v4.services.ItemService;

import com.chargebee.v4.services.CollectionsPaymentPromiseService;

import com.chargebee.v4.services.PreferenceService;

import com.chargebee.v4.services.RampService;

import com.chargebee.v4.services.OmnichannelOneTimeOrderService;

import com.chargebee.v4.services.DifferentialPriceService;

import com.chargebee.v4.services.AdditionalBillingLogiqService;

import com.chargebee.v4.services.SiteMigrationDetailService;

import com.chargebee.v4.services.PaymentScheduleSchemeService;

import com.chargebee.v4.services.CardService;

import com.chargebee.v4.services.FullExportService;

import com.chargebee.v4.services.VirtualBankAccountService;

import com.chargebee.v4.services.EmailLogService;

import com.chargebee.v4.services.PricingPageSessionService;

import com.chargebee.v4.services.SubscriptionService;

import com.chargebee.v4.services.PromotionalCreditService;

import com.chargebee.v4.services.BrandConfigurationService;

import com.chargebee.v4.services.FeatureService;

import com.chargebee.v4.services.UnbilledChargesSettingService;

import com.chargebee.v4.services.CurrencyService;

import com.chargebee.v4.services.EventService;

import com.chargebee.v4.services.UsageFileService;

import com.chargebee.v4.services.NonSubscriptionService;

import com.chargebee.v4.services.DisputeService;

import com.chargebee.v4.services.ResourceMigrationService;

import com.chargebee.v4.services.ProductService;

import com.chargebee.v4.services.PreferenceDefinitionService;

import com.chargebee.v4.services.CouponCodeService;

import com.chargebee.v4.services.AddressService;

import com.chargebee.v4.services.CouponService;

import com.chargebee.v4.services.ItemPriceService;

import com.chargebee.v4.services.OfferFulfillmentService;

import com.chargebee.v4.services.PaymentVoucherService;

import com.chargebee.v4.services.ThirdPartyEntityMappingService;

import com.chargebee.v4.services.VaultedPaymentMethodService;

import com.chargebee.v4.services.UsageChargeService;

import com.chargebee.v4.services.ThirdPartyConfigurationService;

import com.chargebee.v4.services.UnbilledChargeService;

import com.chargebee.v4.services.GatewayWebhookLogService;

import com.chargebee.v4.services.TransactionService;

import com.chargebee.v4.services.ThirdPartySyncDetailService;

import com.chargebee.v4.services.PriceRampService;

import com.chargebee.v4.services.EinvoiceService;

import com.chargebee.v4.services.QuoteEntitlementService;

import com.chargebee.v4.services.TimeMachineService;

import com.chargebee.v4.services.InAppSubscriptionService;

import com.chargebee.v4.services.CreditRateService;

import com.chargebee.v4.services.CreditNoteService;

import com.chargebee.v4.services.CouponSetService;

import com.chargebee.v4.services.Pc2MigrationItemService;

import com.chargebee.v4.services.BusinessRuleService;

import com.chargebee.v4.services.VariantService;

import com.chargebee.v4.services.Pc2MigrationItemFamilyService;

import com.chargebee.v4.services.RecordedPurchaseService;

import com.chargebee.v4.services.ExportService;

import com.chargebee.v4.services.OrganizationDetailService;

import com.chargebee.v4.services.CustomerEntitlementService;

import com.chargebee.v4.services.PersonalizedOfferService;

import com.chargebee.v4.services.OmnichannelSubscriptionService;

import com.chargebee.v4.services.OmnichannelSubscriptionItemService;

import com.chargebee.v4.services.MeterService;

import com.chargebee.v4.services.EntitlementService;

import com.chargebee.v4.services.CreditRateOverrideService;

import com.chargebee.v4.services.LedgerOperationService;

import com.chargebee.v4.services.PaymentScheduleService;

import com.chargebee.v4.services.UsageSummaryService;

import com.chargebee.v4.services.AlertStatusService;

import com.chargebee.v4.services.SubscriptionSettingService;

import com.chargebee.v4.services.PaymentIntentService;

import com.chargebee.v4.services.LedgerEntryService;

import com.chargebee.v4.services.AttachedItemService;

import com.chargebee.v4.services.UsageEventService;

import com.chargebee.v4.services.MeteredFeatureService;

import com.chargebee.v4.services.PriceVariantService;

import com.chargebee.v4.services.BusinessRulesetService;

import com.chargebee.v4.services.GrantBlockService;

import com.chargebee.v4.services.AddonService;

import com.chargebee.v4.services.TpSiteUserService;

import com.chargebee.v4.services.ConfigurationService;

import com.chargebee.v4.services.Pc2MigrationItemPriceService;

import com.chargebee.v4.services.RuleService;

import com.chargebee.v4.services.MediaService;

import com.chargebee.v4.services.BusinessProfileService;

import com.chargebee.v4.services.RetrySegmentService;

import com.chargebee.v4.services.WebhookEndpointService;

import com.chargebee.v4.services.GatewayRequestLogService;

import com.chargebee.v4.services.AlertService;

import com.chargebee.v4.services.PortalSessionService;

import com.chargebee.v4.services.CreditUnitService;

import com.chargebee.v4.services.HostedPageService;

import com.chargebee.v4.services.PurchaseService;

import com.chargebee.v4.services.ItemFamilyService;

import com.chargebee.v4.services.InvoiceRetryContextService;

import com.chargebee.v4.services.SubscriptionEntitlementService;

import com.chargebee.v4.services.EntitlementOverrideService;

import com.chargebee.v4.services.CommentService;

import com.chargebee.v4.services.InvoiceService;

import com.chargebee.v4.services.CustomerService;

import com.chargebee.v4.services.ItemEntitlementService;

/**
 * Auto-generated interface defining all service access methods. ChargebeeClient implements this
 * interface to provide type-safe access to all services.
 */
public interface ClientMethods {

  /**
   * Access gift-related operations.
   *
   * @return GiftService instance for fluent API access
   */
  GiftService gifts();

  /**
   * Access csv_tax_rule-related operations.
   *
   * @return CsvTaxRuleService instance for fluent API access
   */
  CsvTaxRuleService csvTaxRules();

  /**
   * Access usage-related operations.
   *
   * @return UsageService instance for fluent API access
   */
  UsageService usages();

  /**
   * Access business_entity-related operations.
   *
   * @return BusinessEntityService instance for fluent API access
   */
  BusinessEntityService businessEntities();

  /**
   * Access offer_event-related operations.
   *
   * @return OfferEventService instance for fluent API access
   */
  OfferEventService offerEvents();

  /**
   * Access promotional_grant-related operations.
   *
   * @return PromotionalGrantService instance for fluent API access
   */
  PromotionalGrantService promotionalGrants();

  /**
   * Access pc2_migration-related operations.
   *
   * @return Pc2MigrationService instance for fluent API access
   */
  Pc2MigrationService pc2Migrations();

  /**
   * Access subscription_credit_rate-related operations.
   *
   * @return SubscriptionCreditRateService instance for fluent API access
   */
  SubscriptionCreditRateService subscriptionCreditRates();

  /**
   * Access ledger_account_balance-related operations.
   *
   * @return LedgerAccountBalanceService instance for fluent API access
   */
  LedgerAccountBalanceService ledgerAccountBalances();

  /**
   * Access quote-related operations.
   *
   * @return QuoteService instance for fluent API access
   */
  QuoteService quotes();

  /**
   * Access meter_configuration-related operations.
   *
   * @return MeterConfigurationService instance for fluent API access
   */
  MeterConfigurationService meterConfigurations();

  /**
   * Access estimate-related operations.
   *
   * @return EstimateService instance for fluent API access
   */
  EstimateService estimates();

  /**
   * Access payment_source-related operations.
   *
   * @return PaymentSourceService instance for fluent API access
   */
  PaymentSourceService paymentSources();

  /**
   * Access plan-related operations.
   *
   * @return PlanService instance for fluent API access
   */
  PlanService plans();

  /**
   * Access order-related operations.
   *
   * @return OrderService instance for fluent API access
   */
  OrderService orders();

  /**
   * Access item-related operations.
   *
   * @return ItemService instance for fluent API access
   */
  ItemService items();

  /**
   * Access collections_payment_promise-related operations.
   *
   * @return CollectionsPaymentPromiseService instance for fluent API access
   */
  CollectionsPaymentPromiseService collectionsPaymentPromises();

  /**
   * Access preference-related operations.
   *
   * @return PreferenceService instance for fluent API access
   */
  PreferenceService preferences();

  /**
   * Access ramp-related operations.
   *
   * @return RampService instance for fluent API access
   */
  RampService ramps();

  /**
   * Access omnichannel_one_time_order-related operations.
   *
   * @return OmnichannelOneTimeOrderService instance for fluent API access
   */
  OmnichannelOneTimeOrderService omnichannelOneTimeOrders();

  /**
   * Access differential_price-related operations.
   *
   * @return DifferentialPriceService instance for fluent API access
   */
  DifferentialPriceService differentialPrices();

  /**
   * Access additional_billing_logiq-related operations.
   *
   * @return AdditionalBillingLogiqService instance for fluent API access
   */
  AdditionalBillingLogiqService additionalBillingLogiqs();

  /**
   * Access site_migration_detail-related operations.
   *
   * @return SiteMigrationDetailService instance for fluent API access
   */
  SiteMigrationDetailService siteMigrationDetails();

  /**
   * Access payment_schedule_scheme-related operations.
   *
   * @return PaymentScheduleSchemeService instance for fluent API access
   */
  PaymentScheduleSchemeService paymentScheduleSchemes();

  /**
   * Access card-related operations.
   *
   * @return CardService instance for fluent API access
   */
  CardService cards();

  /**
   * Access full_export-related operations.
   *
   * @return FullExportService instance for fluent API access
   */
  FullExportService fullExports();

  /**
   * Access virtual_bank_account-related operations.
   *
   * @return VirtualBankAccountService instance for fluent API access
   */
  VirtualBankAccountService virtualBankAccounts();

  /**
   * Access email_log-related operations.
   *
   * @return EmailLogService instance for fluent API access
   */
  EmailLogService emailLogs();

  /**
   * Access pricing_page_session-related operations.
   *
   * @return PricingPageSessionService instance for fluent API access
   */
  PricingPageSessionService pricingPageSessions();

  /**
   * Access subscription-related operations.
   *
   * @return SubscriptionService instance for fluent API access
   */
  SubscriptionService subscriptions();

  /**
   * Access promotional_credit-related operations.
   *
   * @return PromotionalCreditService instance for fluent API access
   */
  PromotionalCreditService promotionalCredits();

  /**
   * Access brand_configuration-related operations.
   *
   * @return BrandConfigurationService instance for fluent API access
   */
  BrandConfigurationService brandConfigurations();

  /**
   * Access feature-related operations.
   *
   * @return FeatureService instance for fluent API access
   */
  FeatureService features();

  /**
   * Access unbilled_charges_setting-related operations.
   *
   * @return UnbilledChargesSettingService instance for fluent API access
   */
  UnbilledChargesSettingService unbilledChargesSettings();

  /**
   * Access currency-related operations.
   *
   * @return CurrencyService instance for fluent API access
   */
  CurrencyService currencies();

  /**
   * Access event-related operations.
   *
   * @return EventService instance for fluent API access
   */
  EventService events();

  /**
   * Access usage_file-related operations.
   *
   * @return UsageFileService instance for fluent API access
   */
  UsageFileService usageFiles();

  /**
   * Access non_subscription-related operations.
   *
   * @return NonSubscriptionService instance for fluent API access
   */
  NonSubscriptionService nonSubscriptions();

  /**
   * Access dispute-related operations.
   *
   * @return DisputeService instance for fluent API access
   */
  DisputeService disputes();

  /**
   * Access resource_migration-related operations.
   *
   * @return ResourceMigrationService instance for fluent API access
   */
  ResourceMigrationService resourceMigrations();

  /**
   * Access product-related operations.
   *
   * @return ProductService instance for fluent API access
   */
  ProductService products();

  /**
   * Access preference_definition-related operations.
   *
   * @return PreferenceDefinitionService instance for fluent API access
   */
  PreferenceDefinitionService preferenceDefinitions();

  /**
   * Access coupon_code-related operations.
   *
   * @return CouponCodeService instance for fluent API access
   */
  CouponCodeService couponCodes();

  /**
   * Access address-related operations.
   *
   * @return AddressService instance for fluent API access
   */
  AddressService addresses();

  /**
   * Access coupon-related operations.
   *
   * @return CouponService instance for fluent API access
   */
  CouponService coupons();

  /**
   * Access item_price-related operations.
   *
   * @return ItemPriceService instance for fluent API access
   */
  ItemPriceService itemPrices();

  /**
   * Access offer_fulfillment-related operations.
   *
   * @return OfferFulfillmentService instance for fluent API access
   */
  OfferFulfillmentService offerFulfillments();

  /**
   * Access payment_voucher-related operations.
   *
   * @return PaymentVoucherService instance for fluent API access
   */
  PaymentVoucherService paymentVouchers();

  /**
   * Access third_party_entity_mapping-related operations.
   *
   * @return ThirdPartyEntityMappingService instance for fluent API access
   */
  ThirdPartyEntityMappingService thirdPartyEntityMappings();

  /**
   * Access vaulted_payment_method-related operations.
   *
   * @return VaultedPaymentMethodService instance for fluent API access
   */
  VaultedPaymentMethodService vaultedPaymentMethods();

  /**
   * Access usage_charge-related operations.
   *
   * @return UsageChargeService instance for fluent API access
   */
  UsageChargeService usageCharges();

  /**
   * Access third_party_configuration-related operations.
   *
   * @return ThirdPartyConfigurationService instance for fluent API access
   */
  ThirdPartyConfigurationService thirdPartyConfigurations();

  /**
   * Access unbilled_charge-related operations.
   *
   * @return UnbilledChargeService instance for fluent API access
   */
  UnbilledChargeService unbilledCharges();

  /**
   * Access gateway_webhook_log-related operations.
   *
   * @return GatewayWebhookLogService instance for fluent API access
   */
  GatewayWebhookLogService gatewayWebhookLogs();

  /**
   * Access transaction-related operations.
   *
   * @return TransactionService instance for fluent API access
   */
  TransactionService transactions();

  /**
   * Access third_party_sync_detail-related operations.
   *
   * @return ThirdPartySyncDetailService instance for fluent API access
   */
  ThirdPartySyncDetailService thirdPartySyncDetails();

  /**
   * Access price_ramp-related operations.
   *
   * @return PriceRampService instance for fluent API access
   */
  PriceRampService priceRamps();

  /**
   * Access einvoice-related operations.
   *
   * @return EinvoiceService instance for fluent API access
   */
  EinvoiceService einvoices();

  /**
   * Access quote_entitlement-related operations.
   *
   * @return QuoteEntitlementService instance for fluent API access
   */
  QuoteEntitlementService quoteEntitlements();

  /**
   * Access time_machine-related operations.
   *
   * @return TimeMachineService instance for fluent API access
   */
  TimeMachineService timeMachines();

  /**
   * Access in_app_subscription-related operations.
   *
   * @return InAppSubscriptionService instance for fluent API access
   */
  InAppSubscriptionService inAppSubscriptions();

  /**
   * Access credit_rate-related operations.
   *
   * @return CreditRateService instance for fluent API access
   */
  CreditRateService creditRates();

  /**
   * Access credit_note-related operations.
   *
   * @return CreditNoteService instance for fluent API access
   */
  CreditNoteService creditNotes();

  /**
   * Access coupon_set-related operations.
   *
   * @return CouponSetService instance for fluent API access
   */
  CouponSetService couponSets();

  /**
   * Access pc2_migration_item-related operations.
   *
   * @return Pc2MigrationItemService instance for fluent API access
   */
  Pc2MigrationItemService pc2MigrationItems();

  /**
   * Access business_rule-related operations.
   *
   * @return BusinessRuleService instance for fluent API access
   */
  BusinessRuleService businessRules();

  /**
   * Access variant-related operations.
   *
   * @return VariantService instance for fluent API access
   */
  VariantService variants();

  /**
   * Access pc2_migration_item_family-related operations.
   *
   * @return Pc2MigrationItemFamilyService instance for fluent API access
   */
  Pc2MigrationItemFamilyService pc2MigrationItemFamilies();

  /**
   * Access recorded_purchase-related operations.
   *
   * @return RecordedPurchaseService instance for fluent API access
   */
  RecordedPurchaseService recordedPurchases();

  /**
   * Access export-related operations.
   *
   * @return ExportService instance for fluent API access
   */
  ExportService exports();

  /**
   * Access organization_detail-related operations.
   *
   * @return OrganizationDetailService instance for fluent API access
   */
  OrganizationDetailService organizationDetails();

  /**
   * Access customer_entitlement-related operations.
   *
   * @return CustomerEntitlementService instance for fluent API access
   */
  CustomerEntitlementService customerEntitlements();

  /**
   * Access personalized_offer-related operations.
   *
   * @return PersonalizedOfferService instance for fluent API access
   */
  PersonalizedOfferService personalizedOffers();

  /**
   * Access omnichannel_subscription-related operations.
   *
   * @return OmnichannelSubscriptionService instance for fluent API access
   */
  OmnichannelSubscriptionService omnichannelSubscriptions();

  /**
   * Access omnichannel_subscription_item-related operations.
   *
   * @return OmnichannelSubscriptionItemService instance for fluent API access
   */
  OmnichannelSubscriptionItemService omnichannelSubscriptionItems();

  /**
   * Access meter-related operations.
   *
   * @return MeterService instance for fluent API access
   */
  MeterService meters();

  /**
   * Access entitlement-related operations.
   *
   * @return EntitlementService instance for fluent API access
   */
  EntitlementService entitlements();

  /**
   * Access credit_rate_override-related operations.
   *
   * @return CreditRateOverrideService instance for fluent API access
   */
  CreditRateOverrideService creditRateOverrides();

  /**
   * Access ledger_operation-related operations.
   *
   * @return LedgerOperationService instance for fluent API access
   */
  LedgerOperationService ledgerOperations();

  /**
   * Access payment_schedule-related operations.
   *
   * @return PaymentScheduleService instance for fluent API access
   */
  PaymentScheduleService paymentSchedules();

  /**
   * Access usage_summary-related operations.
   *
   * @return UsageSummaryService instance for fluent API access
   */
  UsageSummaryService usageSummaries();

  /**
   * Access alert_status-related operations.
   *
   * @return AlertStatusService instance for fluent API access
   */
  AlertStatusService alertStatuses();

  /**
   * Access subscription_setting-related operations.
   *
   * @return SubscriptionSettingService instance for fluent API access
   */
  SubscriptionSettingService subscriptionSettings();

  /**
   * Access payment_intent-related operations.
   *
   * @return PaymentIntentService instance for fluent API access
   */
  PaymentIntentService paymentIntents();

  /**
   * Access ledger_entry-related operations.
   *
   * @return LedgerEntryService instance for fluent API access
   */
  LedgerEntryService ledgerEntries();

  /**
   * Access attached_item-related operations.
   *
   * @return AttachedItemService instance for fluent API access
   */
  AttachedItemService attachedItems();

  /**
   * Access usage_event-related operations.
   *
   * @return UsageEventService instance for fluent API access
   */
  UsageEventService usageEvents();

  /**
   * Access metered_feature-related operations.
   *
   * @return MeteredFeatureService instance for fluent API access
   */
  MeteredFeatureService meteredFeatures();

  /**
   * Access price_variant-related operations.
   *
   * @return PriceVariantService instance for fluent API access
   */
  PriceVariantService priceVariants();

  /**
   * Access business_ruleset-related operations.
   *
   * @return BusinessRulesetService instance for fluent API access
   */
  BusinessRulesetService businessRulesets();

  /**
   * Access grant_block-related operations.
   *
   * @return GrantBlockService instance for fluent API access
   */
  GrantBlockService grantBlocks();

  /**
   * Access addon-related operations.
   *
   * @return AddonService instance for fluent API access
   */
  AddonService addons();

  /**
   * Access tp_site_user-related operations.
   *
   * @return TpSiteUserService instance for fluent API access
   */
  TpSiteUserService tpSiteUsers();

  /**
   * Access configuration-related operations.
   *
   * @return ConfigurationService instance for fluent API access
   */
  ConfigurationService configurations();

  /**
   * Access pc2_migration_item_price-related operations.
   *
   * @return Pc2MigrationItemPriceService instance for fluent API access
   */
  Pc2MigrationItemPriceService pc2MigrationItemPrices();

  /**
   * Access rule-related operations.
   *
   * @return RuleService instance for fluent API access
   */
  RuleService rules();

  /**
   * Access media-related operations.
   *
   * @return MediaService instance for fluent API access
   */
  MediaService medias();

  /**
   * Access business_profile-related operations.
   *
   * @return BusinessProfileService instance for fluent API access
   */
  BusinessProfileService businessProfiles();

  /**
   * Access retry_segment-related operations.
   *
   * @return RetrySegmentService instance for fluent API access
   */
  RetrySegmentService retrySegments();

  /**
   * Access webhook_endpoint-related operations.
   *
   * @return WebhookEndpointService instance for fluent API access
   */
  WebhookEndpointService webhookEndpoints();

  /**
   * Access gateway_request_log-related operations.
   *
   * @return GatewayRequestLogService instance for fluent API access
   */
  GatewayRequestLogService gatewayRequestLogs();

  /**
   * Access alert-related operations.
   *
   * @return AlertService instance for fluent API access
   */
  AlertService alerts();

  /**
   * Access portal_session-related operations.
   *
   * @return PortalSessionService instance for fluent API access
   */
  PortalSessionService portalSessions();

  /**
   * Access credit_unit-related operations.
   *
   * @return CreditUnitService instance for fluent API access
   */
  CreditUnitService creditUnits();

  /**
   * Access hosted_page-related operations.
   *
   * @return HostedPageService instance for fluent API access
   */
  HostedPageService hostedPages();

  /**
   * Access purchase-related operations.
   *
   * @return PurchaseService instance for fluent API access
   */
  PurchaseService purchases();

  /**
   * Access item_family-related operations.
   *
   * @return ItemFamilyService instance for fluent API access
   */
  ItemFamilyService itemFamilies();

  /**
   * Access invoice_retry_context-related operations.
   *
   * @return InvoiceRetryContextService instance for fluent API access
   */
  InvoiceRetryContextService invoiceRetryContexts();

  /**
   * Access subscription_entitlement-related operations.
   *
   * @return SubscriptionEntitlementService instance for fluent API access
   */
  SubscriptionEntitlementService subscriptionEntitlements();

  /**
   * Access entitlement_override-related operations.
   *
   * @return EntitlementOverrideService instance for fluent API access
   */
  EntitlementOverrideService entitlementOverrides();

  /**
   * Access comment-related operations.
   *
   * @return CommentService instance for fluent API access
   */
  CommentService comments();

  /**
   * Access invoice-related operations.
   *
   * @return InvoiceService instance for fluent API access
   */
  InvoiceService invoices();

  /**
   * Access customer-related operations.
   *
   * @return CustomerService instance for fluent API access
   */
  CustomerService customers();

  /**
   * Access item_entitlement-related operations.
   *
   * @return ItemEntitlementService instance for fluent API access
   */
  ItemEntitlementService itemEntitlements();
}
