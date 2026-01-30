package models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Status2FA extends Dto {
    @JsonProperty("superadmins-role-exclude")
    private String superadminsRoleExclude;
    @JsonProperty("redirect-user-custom-page")
    private String redirectUserCustomPage;
    @JsonProperty("grace-policy")
    private String gracePolicy;
    @JsonProperty("superadmins-role-add")
    private String superadminsRoleAdd;
    @JsonProperty("grace-period-denominator")
    private String gracePeriodDenominator;
    @JsonProperty("enforcement-policy")
    private String enforcementPolicy;
    @JsonProperty("hide_remove_button")
    private String hideRemoveButton;
    @JsonProperty("grace-period")
    private String gracePeriod;
    @JsonProperty("enable_totp")
    private String enableTotp;
    @JsonProperty("backup_codes_enabled")
    private String backupCodesEnabled;
    @JsonProperty("specify-email_hotp")
    private String specifyEmailHotp;
    @JsonProperty("enable_destroy_session")
    private String enableDestroySession;
    @JsonProperty("grace-policy-after-expire-action")
    private String gracePolicyAfterExpireAction;
    @JsonProperty("redirect-user-custom-page-global")
    private String redirectUserCustomPageGlobal;
    @JsonProperty("grace-period-expiry-time")
    private String gracePeriodExpiryTime;
    @JsonProperty("2fa_settings_last_updated_by")
    private String lastUpdatedBy;
    @JsonProperty("limit_access")
    private String limitAccess;
    @JsonProperty("enable_email")
    private String enableEmail;
    @JsonProperty("included_sites")
    private String[] includedSites;
    @JsonProperty("enforced_roles")
    private String[] enforcedRoles;
    @JsonProperty("enforced_users")
    private String[] enforcedUsers;
    @JsonProperty("excluded_users")
    private String[] excludedUsers;
    @JsonProperty("excluded_roles")
    private String[] excludedRoles;
    @JsonProperty("excluded_sites")
    private String[] excludedSites;
    @JsonProperty("create-custom-user-page")
    private String createCustomUserPage;
    @JsonProperty("custom-user-page-url")
    private String customUserPageUrl;
    @JsonProperty("custom-user-page-id")
    private String customUserPageId;
    @JsonProperty("separate-multisite-page-url")
    private String separateMultisitePageUrl;
    @JsonProperty("grace-policy-notification-show")
    private String gracePolicyNotificationShow;
    @JsonProperty("password-reset-2fa-show")
    private String passwordReset2faShow;
    @JsonProperty("methods_order")
    @JsonIgnore
    private String methodsOrder;
}
