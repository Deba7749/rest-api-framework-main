package org.op_ra.tests.remedyadminservice;

import io.restassured.response.Response;
import org.op_ra.annotations.Environment;
import org.op_ra.annotations.FrameworkAnnotation;
import org.op_ra.endpoints.RemedyAdminEndpoints;
import org.op_ra.enums.CategoryType;
import org.op_ra.enums.HttpMethod;
import org.op_ra.enums.HttpStatusCode;
import org.op_ra.requestbuilder.ApiRequestBuilder;
import org.op_ra.verifications.CommonsHelper;
import org.op_ra.verifications.JsonVerifications;
import org.testng.annotations.Test;

@Environment("REMEDYADMIN")
public class TestServicesLookups extends BaseTest {

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC001_GET_ListAllProviderLookups() {
        final String PROVIDER_LOOKUPS_SCHEMA = "schemas/json/ServicesLookups/ProviderLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ALL_PROVIDERS_LOOKUPS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, PROVIDER_LOOKUPS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC002_GET_ListAllCallManagerLookups() {
        final String ADMIN_CALL_MANAGER_LOOKUPS_SCHEMA = "schemas/json/ServicesLookups/AdminCallManagerLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ADMIN_CALL_MANAGER_LOOKUPS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, ADMIN_CALL_MANAGER_LOOKUPS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC003_GET_ListAllCptCodeMasterLookups() {
        final String CPT_CODE_MASTER_LOOKUPS_SCHEMA = "schemas/json/ServicesLookups/CptCodeMasterLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.CPT_CODE_MASTER_LOOKUPS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, CPT_CODE_MASTER_LOOKUPS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC004_GET_ListAllManageUserLookups() {
        final String MANAGE_USER_LOOKUPS_SCHEMA = "schemas/json/ServicesLookups/ManageUserLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.MANAGE_USER_LOOKUPS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, MANAGE_USER_LOOKUPS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC005_GET_ListAllNotificationCallTypesLookups() {
        final String NOTIFICATION_PREFERENCE_LOOKUPS_CALL_TYPES_SCHEMA = "schemas/json/ServicesLookups/NotificationPreferenceCallTypesLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.NOTIFICATION_PREFERENCE_LOOKUPS_CALL_TYPES)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, NOTIFICATION_PREFERENCE_LOOKUPS_CALL_TYPES_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC006_GET_ListAllNotificationPagerCarriersLookups() {
        final String NOTIFICATION_PREFERENCE_LOOKUPS_PAGER_CARRIERS_SCHEMA = "schemas/json/ServicesLookups/NotificationPreferencePagerCarriersLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.NOTIFICATION_PREFERENCE_LOOKUPS_PAGER_CARRIERS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, NOTIFICATION_PREFERENCE_LOOKUPS_PAGER_CARRIERS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC007_GET_ListAllRosterHospitalsLookups() {
        final String ROSTER_LOOKUPS_HOSPITALS_SCHEMA = "schemas/json/ServicesLookups/RosterHospitalsLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ROSTER_LOOKUPS_HOSPITALS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, ROSTER_LOOKUPS_HOSPITALS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC008_GET_ListAllRosterProvidersLookups() {
        final String ROSTER_LOOKUPS_PROVIDERS_SCHEMA = "schemas/json/ServicesLookups/RostersProvidersLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ROSTER_LOOKUPS_PROVIDERS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, ROSTER_LOOKUPS_PROVIDERS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC009_GET_ListAllOfficeAplicationTimeZonesLookups() {
        final String OFFICE_LOOKUPS_APPLICATION_TIME_ZONES_SCHEMA = "schemas/json/ServicesLookups/OfficeApplicationTimeZoneLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_APPLICATION_TIME_ZONES)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, OFFICE_LOOKUPS_APPLICATION_TIME_ZONES_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC0010_GET_ListAllOfficeCallCentersLookups() {
        final String OFFICE_LOOKUPS_CALL_CENTERS_SCHEMA = "schemas/json/ServicesLookups/OfficeCallCentersLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_CALL_CENTERS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertResponseIsValidJsonArray(softAssert, response);
        JsonVerifications.assertJsonArraySchemaAllowEmpty(softAssert, response, OFFICE_LOOKUPS_CALL_CENTERS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC0011_GET_ListAllOfficePracticesLookups() {
        final String OFFICE_LOOKUPS_PRACTICES_SCHEMA = "schemas/json/ServicesLookups/OfficePracticesLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_PRACTICES)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, OFFICE_LOOKUPS_PRACTICES_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC0012_GET_ListAllOfficePracticesTypesLookups() {
        final String OFFICE_LOOKUPS_PRACTICE_TYPES_SCHEMA = "schemas/json/ServicesLookups/OfficePracticeTypesLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_PRACTICE_TYPES)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, OFFICE_LOOKUPS_PRACTICE_TYPES_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC0013_GET_ListAllOnCallOverrideLookups() {
        final String ONCALL_OVERRIDE_LOOKUPS_PROVIDERS_SCHEMA = "schemas/json/ServicesLookups/OnCallOverrideProvidersLookupsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ONCALL_OVERRIDE_LOOKUPS_PROVIDERS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertJsonArrayNotEmpty(softAssert, response);
        JsonVerifications.assertJsonArraySchema(softAssert, response, ONCALL_OVERRIDE_LOOKUPS_PROVIDERS_SCHEMA);
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = { CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC014_POST_ProviderLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ALL_PROVIDERS_LOOKUPS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC015_POST_CallManagerLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ADMIN_CALL_MANAGER_LOOKUPS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC016_POST_CptCodeMasterLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.CPT_CODE_MASTER_LOOKUPS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC017_POST_ManageUserLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.MANAGE_USER_LOOKUPS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC018_POST_NotificationCallTypesLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.NOTIFICATION_PREFERENCE_LOOKUPS_CALL_TYPES)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC019_POST_NotificationPagerCarriersLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.NOTIFICATION_PREFERENCE_LOOKUPS_PAGER_CARRIERS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC020_POST_RosterHospitalsLookup() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ROSTER_LOOKUPS_HOSPITALS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC021_POST_RosterProvidersLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ROSTER_LOOKUPS_PROVIDERS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC022_POST_OfficeAplicationTimeZonesLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_APPLICATION_TIME_ZONES)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin","fullRegression"})
    public void TC023_POST_OfficeCallCentersLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_CALL_CENTERS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin","fullRegression"})
    public void TC024_POST_ListAllOfficePracticesLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_PRACTICES)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC025_POST_OfficePracticesTypesLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.OFFICE_LOOKUPS_PRACTICE_TYPES)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }

    @FrameworkAnnotation(category = {CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "fullRegression"})
    public void TC026_POST_OnCallOverrideLookups() {
        Response response = new ApiRequestBuilder.Builder()
                .endpoint(RemedyAdminEndpoints.ONCALL_OVERRIDE_LOOKUPS_PROVIDERS)
                .method(HttpMethod.POST.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        softAssert.assertAll();

    }
}
