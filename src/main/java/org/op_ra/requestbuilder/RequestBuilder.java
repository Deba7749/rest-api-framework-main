package org.op_ra.requestbuilder;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.op_ra.enums.ConfigProperties;
import org.op_ra.reports.ExtentLogger;
import org.op_ra.utils.PropertyUtils;

import static io.restassured.RestAssured.given;
import static org.op_ra.enums.LogType.INFO;
import static org.op_ra.reports.FrameworkLogger.log;
import static org.op_ra.utils.PropertyUtils.getValue;

public class RequestBuilder {

    /**
     * Helper method to apply authentication based on the configured auth type
     */
    private static RequestSpecification applyAuthentication(RequestSpecification spec) {
        String authType = AuthorizationManager.getAuthType().toLowerCase();

        switch (authType) {
            case "bearer":
                String bearerToken = AuthorizationManager.getBearerToken();
                String authPrefix = AuthorizationManager.getAuthPrefix();
                return spec.header("Authorization", authPrefix + " " + bearerToken);

            case "oauth2":
            case "oauth 2.0":
                String token = AuthorizationManager.getCurrentSessionToken();
                return spec.auth().oauth2(token);

            case "basic":
                String username = AuthorizationManager.getUserName();
                String password = AuthorizationManager.getPassword();
                return spec.auth().preemptive().basic(username, password);

            case "apikey":
                String apiKey = AuthorizationManager.getApiKey();
                return spec.auth().oauth2(apiKey);

            default:
                log(INFO, "Unknown auth type: " + authType + ", using OAuth2 as fallback");
                String fallbackToken = AuthorizationManager.getCurrentSessionToken();
                return spec.auth().oauth2(fallbackToken);
        }
    }

    public static Response requestGetCall(String endpoint) {
        RequestSpecification spec = given();
        spec = applyAuthentication(spec);

        Response response = spec
                .header("x-organizationid", PropertyUtils.getValue(ConfigProperties.ORGANIZATIONIDHEADER))
                .when().get(endpoint)
                .then()
                .extract()
                .response();
        log(INFO, "Received response with status code: " + response.getStatusCode());
        ExtentLogger.log("Received response with status code: " + response.getStatusCode());
        log(INFO, "Response Time : " + response.getTime() + " (ms)");
        ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");
        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            ExtentLogger.logPrettyJsonResponseToReport(response);
        }
        return response;
    }


    public static boolean requestGetCallUsingInvalidToken(String endpoint) {
        Response response = given()
                .auth()
                .oauth2(PropertyUtils.getValue(ConfigProperties.APIKEY))
                .header("x-organizationid", PropertyUtils.getValue(ConfigProperties.ORGANIZATIONIDHEADER))
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        log(INFO, "Received response with status code: " + response.getStatusCode());
        ExtentLogger.log("Received response with status code: " + response.getStatusCode());
        log(INFO, "Response Time : " + response.getTime() + " (ms)");
        ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");

        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            ExtentLogger.logPrettyJsonResponseToReport(response);
        }

        return response.getStatusCode() == 401;
    }

    public static boolean requestInvalidReadGetCall(String endpoint) {
        RequestSpecification spec = given();
        spec = applyAuthentication(spec);

        Response response = spec
                .header("x-organizationid", PropertyUtils.getValue(ConfigProperties.ORGANIZATIONIDHEADER))
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        log(INFO, "Received response with status code: " + response.getStatusCode());
        ExtentLogger.log("Received response with status code: " + response.getStatusCode());
        log(INFO, "Response Time : " + response.getTime() + " (ms)");
        ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");

        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            ExtentLogger.logPrettyJsonResponseToReport(response);
        }

        return response.getStatusCode() == 404;
    }


    public static Response requestPostCall(String endpoint, String requestBody) {
        RequestSpecification spec = given();
        spec = applyAuthentication(spec);

        Response response = spec
                .header("x-organizationid", PropertyUtils.getValue(ConfigProperties.ORGANIZATIONIDHEADER))
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().post(endpoint)
                .then()
                .extract()
                .response();
        log(INFO, "Received response with status code: " + response.getStatusCode());
        ExtentLogger.log("Received response with status code: " + response.getStatusCode());
        log(INFO, "Response Time : " + response.getTime() + " (ms)");
        ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");
        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            ExtentLogger.logPrettyJsonResponseToReport(response);
        }
        return response;
    }

    public static Response requestPutCall(String endpoint, String requestBody) {
        RequestSpecification spec = given();
        spec = applyAuthentication(spec);

        Response response = spec
                .header("x-organizationid", PropertyUtils.getValue(ConfigProperties.ORGANIZATIONIDHEADER))
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when().put(endpoint)
                .then()
                .extract()
                .response();
        log(INFO, "Received response with status code: " + response.getStatusCode());
        ExtentLogger.log("Received response with status code: " + response.getStatusCode());
        log(INFO, "Response Time : " + response.getTime() + " (ms)");
        ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");
        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            ExtentLogger.logPrettyJsonResponseToReport(response);
        }
        return response;
    }

}
