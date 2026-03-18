package org.op_ra.requestbuilder;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.op_ra.enums.ConfigProperties;
import org.op_ra.enums.LogType;
import org.op_ra.utils.PropertyUtils;

import static org.op_ra.reports.FrameworkLogger.log;

/**
 * This class manages authorization for the application using various authentication methods.
 * It provides methods to retrieve authentication-related properties and obtain access tokens.
 */
public final class AuthorizationManager {

    private AuthorizationManager() {
    }

    private static String getRequiredProperty(ConfigProperties key, String errorMessage) {
        String prop = PropertyUtils.getValue(key);
        if (prop != null) {
            return prop;
        } else {
            throw new RuntimeException(errorMessage);
        }
    }

    public static String getClientId() {
        return getRequiredProperty(ConfigProperties.CLIENTID, "Property client_id is not specified in the properties file");
    }

    public static String getClientSecret() {
        return getRequiredProperty(ConfigProperties.CLIENTSECRET, "Property client_secret is not specified in the properties file");
    }

    public static String getAuthType() {
        return getRequiredProperty(ConfigProperties.AUTHTYPE, "Property auth_type is not specified in the properties file");
    }

    public static String getAccessTokenURL() {
        return getRequiredProperty(ConfigProperties.ACCESSTOKENURL, "Property access_token_url is not specified in the properties file");
    }

    public static String getUserName() {
        return getRequiredProperty(ConfigProperties.USERNAME, "Property username is not specified in the properties file");
    }

    public static String getPassword() {
        return getRequiredProperty(ConfigProperties.PASSWORD, "Property password is not specified in the properties file");
    }

    public static String getApiKey() {
        return getRequiredProperty(ConfigProperties.APIKEY, "Property api_key is not specified in the properties file");
    }

    public static String getScope() {
        return getRequiredProperty(ConfigProperties.SCOPE, "Property scope is not specified in the properties file");
    }

    public static String getAuthPrefix() {
        return getRequiredProperty(ConfigProperties.AUTHPREFIX, "Property auth_prefix is not specified in the properties file");
    }

    public static String getAudience() {
        return getRequiredProperty(ConfigProperties.AUDIENCE, "Property audience is not specified in the properties file");
    }

    public static String getBearerToken() {
        return getRequiredProperty(ConfigProperties.BEARERTOKEN, "Property bearertoken is not specified in the properties file");
    }

    public static String getCurrentSessionToken() {
        String authType = getAuthType().toLowerCase();

        switch (authType) {
            case "bearer":
                // For Bearer token authentication, return the token directly
                return getBearerToken();

            case "oauth2":
            case "oauth 2.0":
                // For OAuth2 authentication, get token from authorization server
                return getOAuth2Token();

            case "basic":
                // For Basic authentication, return null (handled differently in RequestBuilder)
                return null;

            case "apikey":
                // For API Key authentication, return the API key
                return getApiKey();

            default:
                log(LogType.ERROR, "Unsupported authentication type: " + authType);
                return null;
        }
    }

    private static String getOAuth2Token() {
        try {
            // Disable SSL verification (use it cautiously)
            RestAssured.useRelaxedHTTPSValidation();
            Response response = RestAssured.given()
                    .auth().preemptive().basic(getClientId(), getClientSecret())
                    .contentType("application/x-www-form-urlencoded")
                    .formParams("grant_type", "client_credentials")
                    .formParam("scope", getScope())
                    .when()
                    .post(getAccessTokenURL());
            if (response.getStatusCode() == 200) {
                String accessToken = response.jsonPath().getString("access_token");
                System.setProperty("auth_token", accessToken);
                return accessToken;
            } else {
                log(LogType.ERROR, "OAuth2 authentication failed with status code: " + response.getStatusCode());
                return null;
            }
        } catch (RuntimeException e) {
            log(LogType.ERROR, "OAuth2 authentication failed: " + e.getMessage());
            return null;
        }
    }
}




