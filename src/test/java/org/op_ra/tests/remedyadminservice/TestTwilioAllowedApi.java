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
import org.op_ra.verifications.TextVerifications;
import org.testng.annotations.Test;

@Environment("REMEDYADMIN")
public class TestTwilioAllowedApi extends BaseTest {

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC001_GET_ListTwilioJwt() {
        Response response = new ApiRequestBuilder.Builder()
                .basePath(RemedyAdminEndpoints.BASE_TWILIO_ALLOWED_API)
                .endpoint(RemedyAdminEndpoints.TWILIO_JWT)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        CommonsHelper.bodyIsNotEmpty(softAssert, response.asString());
        TextVerifications.containsText(softAssert, response.asString(), "token");
        softAssert.assertAll();
    }

    @FrameworkAnnotation(category = {CategoryType.HIGH_LEVEL_TESTING, CategoryType.FULL_REGRESSION})
    @Test(groups = {"remedyAdmin", "highLevel", "fullRegression"})
    public void TC002_GET_ListAllTwilioRooms() {
        final String TWILIO_ROOMS_SCHEMA = "schemas/json/TwilioAllowedApi/GetRoomsSchema.json";
        Response response = new ApiRequestBuilder.Builder()
                .basePath(RemedyAdminEndpoints.BASE_TWILIO_ALLOWED_API)
                .endpoint(RemedyAdminEndpoints.TWILIO_ROOMS)
                .method(HttpMethod.GET.name())
                .build().send();

        CommonsHelper.assertStatusCodeAndResponseTime(softAssert, response, MAX_LIMIT, HttpStatusCode.OK.getCode());
        JsonVerifications.assertResponseIsValidJsonArray(softAssert, response);
        JsonVerifications.assertJsonArraySchemaAllowEmpty(softAssert, response, TWILIO_ROOMS_SCHEMA);
        softAssert.assertAll();

    }
}
