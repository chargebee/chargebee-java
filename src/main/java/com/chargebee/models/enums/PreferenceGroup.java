package com.chargebee.models.enums;

public enum PreferenceGroup {
    UNBILLED_CHARGES,
    UPDATE_SUBSCRIPTIONS,
    BACKDATING_SUBSCRIPTIONS_AND_INVOICES,
    SUBSCRIPTION_REACTIVATION,
    TRIAL_END_ACTIONS,
    _UNKNOWN; /*Indicates unexpected value for this enum. You can get this when there is a
    java-client version incompatibility. We suggest you to upgrade to the latest version */
}