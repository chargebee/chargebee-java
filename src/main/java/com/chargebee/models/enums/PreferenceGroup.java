package com.chargebee.models.enums;

public enum PreferenceGroup {
    UNBILLED_CHARGES,
    UPDATE_SUBSCRIPTIONS,
    BACKDATING_SUBSCRIPTIONS_AND_INVOICES,
    SUBSCRIPTION_REACTIVATION,
    TRIAL_END_ACTIONS,
    FLEXIBLE_MONTHLY_RECURRING_REVENUE,
    PAUSE_SUBSCRIPTION,
    SUB_CANCELATION,
    GIFT_SUBSCRIPTION,
    ACCOUNT_HIERARCHY,
    BILLING_COUPON_PREFERENCES,
    PRICE_OVERRIDE,
    CONTRACT_TERMS,
    CONSOLIDATED_INVOICING,
    ADVANCED_INVOICES,
    AUTO_ADJUST_LOW_AMOUNT_DUE_INVOICES,
    _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
    java-client version incompatibility. We suggest you to upgrade to the latest version */
}