package org.op_ra.endpoints;

public class RemedyAdminEndpoints {
    //Base path
    private static final String BASE_PATH = "";

    //Lookups Endpoints
    public static final String ALL_PROVIDERS_LOOKUPS = "/ProviderLookups/pagercarriers";
    public static final String ADMIN_CALL_MANAGER_LOOKUPS = "/AdminCallManagerLookups/calltypes";
    public static final String CPT_CODE_MASTER_LOOKUPS = "/CptCodeMasterLookups/cptcodecategories";
    public static final String MANAGE_USER_LOOKUPS = "/ManageUserLookups/roletypes";
    public static final String NOTIFICATION_PREFERENCE_LOOKUPS_CALL_TYPES = "/NotificationPreferenceLookups/calltypes";
    public static final String NOTIFICATION_PREFERENCE_LOOKUPS_PAGER_CARRIERS = "/NotificationPreferenceLookups/pagercarriers";
    public static final String ROSTER_LOOKUPS_HOSPITALS = "/RosterLookups/hospitals";
    public static final String ROSTER_LOOKUPS_PROVIDERS = "/RosterLookups/providers";
    public static final String OFFICE_LOOKUPS_APPLICATION_TIME_ZONES = "/OfficeLookups/applicationtimezones";
    public static final String OFFICE_LOOKUPS_CALL_CENTERS = "/OfficeLookups/callcenters";
    public static final String OFFICE_LOOKUPS_PRACTICES = "/OfficeLookups/practices";
    public static final String OFFICE_LOOKUPS_PRACTICE_TYPES = "/OfficeLookups/practicetypes";
    public static final String ONCALL_OVERRIDE_LOOKUPS_PROVIDERS = "/OnCallOverrideLookups/providers";

    //TwilioAllowedApi Endpoints
    public static final String BASE_TWILIO_ALLOWED_API = "/TwilioAllowedAPI";
    public static final String TWILIO_JWT = "/GetTwilioJwt";
    public static final String TWILIO_ROOMS = "/GetRooms";


}
