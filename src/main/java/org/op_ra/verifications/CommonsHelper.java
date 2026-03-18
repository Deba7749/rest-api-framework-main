package org.op_ra.verifications;

import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;


public class CommonsHelper {

    public static void assertStatusCodeAndResponseTime(SoftAssert softAssert, Response response, long maxLimit, int statusCode) {
        softAssert.assertEquals(response.getStatusCode(), statusCode, "Expected status code: " + statusCode);
        softAssert.assertTrue(response.getTime() < maxLimit, "Expected response time less than: " + maxLimit);
    }

    public static void bodyIsNotEmpty(SoftAssert softAssert, String responseBody) {
        softAssert.assertNotNull(responseBody, "Response body is null");
        softAssert.assertFalse(responseBody.isEmpty(), "Response body is empty");
    }

}
