package org.op_ra.requestbuilder;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.http.HttpVersion;
import org.op_ra.enums.EnvironmentProperties;
import org.op_ra.reports.ExtentLogger;
import org.op_ra.utils.EnvironmentConfigUtils;

import java.util.Map;

import static org.op_ra.enums.LogType.ERROR;
import static org.op_ra.enums.LogType.INFO;
import static org.op_ra.reports.FrameworkLogger.log;

public class ApiRequestBuilder {

    private String baseUri;
    private String basePath;
    private String endpoint;
    private Map<String, String> headers;
    private Map<String, String> queryParams;
    private Map<String, String> pathParams;
    private Object body;
    private String userName;
    private String password;
    private String bearerToken;
    private String method;
    private boolean forceHTTP1_0;

    private ApiRequestBuilder() { }

    public static class Builder {
        private final ApiRequestBuilder request;

        public Builder() {
            request = new ApiRequestBuilder();
        }

        public Builder baseUri(String baseUri) {
            request.baseUri = baseUri;
            return this;
        }

        public Builder basePath(String basePath) {
            request.basePath = basePath;
            return this;
        }

        public Builder endpoint(String endpoint) {
            request.endpoint = endpoint;
            return this;
        }

        public Builder headers(Map<String, String> headers) {
            request.headers = headers;
            return this;
        }

        public Builder queryParams(Map<String, String> queryParams) {
            request.queryParams = queryParams;
            return this;
        }

        public Builder pathParams(Map<String, String> pathParams) {
            request.pathParams = pathParams;
            return this;
        }

        public Builder body(Object body) {
            request.body = body;
            return this;
        }

        public Builder basicAuth(String userName, String password) {
            request.userName = userName;
            request.password = password;

            return this;
        }

        public Builder bearerToken(String token) {
            request.bearerToken = token;

            return this;
        }

        public Builder forceHTTP1_0Config(boolean forceHTTP1_0) {
            request.forceHTTP1_0 = forceHTTP1_0;
            return this;
        }

        public Builder method(String method) {
            request.method = method.toUpperCase();
            return this;
        }

        public ApiRequestBuilder build() {
            return request;
        }
    }

    public Response send() {

        setHTTP1_0Config(forceHTTP1_0);

        RequestSpecification spec = RestAssured.given()
                .relaxedHTTPSValidation()
                .header("Expect", "") // Remove Expect header to avoid 417 errors
                .header("Accept", "application/json")
                .header("User-Agent", "Remedy-Admin-Test-Client/1.0");

        if (baseUri == null) {
            spec.baseUri(EnvironmentConfigUtils.getValue(EnvironmentProperties.BASEURL));
        } else {
            spec.baseUri(baseUri);
        }

        if (basePath != null) spec.basePath(basePath);
        if (headers != null) spec.headers(headers);
        if (pathParams != null) spec.pathParams(pathParams);
        if (queryParams != null) spec.queryParams(queryParams);
        if (body != null) spec.body(body).contentType(ContentType.JSON);

        // Build and log the complete request URL
        String completeUrl = buildCompleteUrl();
        log(INFO, "Requesting " + method + " endpoint - " + completeUrl);
        ExtentLogger.log("Requesting " + method + " endpoint - " + completeUrl);

        // log the header requests
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                log(INFO, "Request Header: " + entry.getKey() + " = " + entry.getValue());
                ExtentLogger.log("Request Header: " + entry.getKey() + " = " + entry.getValue());
            }
        }

        // Apply authentication based on priority: explicit params > environment config
        if (bearerToken != null) {
            spec.header("Authorization", "Bearer " + bearerToken);
        } else if (userName != null && password != null) {
            spec.auth().preemptive().basic(userName, password);
        } else {
            // Use environment-based authentication if no explicit auth provided
            applyEnvironmentAuthentication(spec);
        }

        // Add organization ID header if available from environment
        try {
            String orgId = EnvironmentConfigUtils.getValue(EnvironmentProperties.ORGANIZATIONIDHEADER);
            if (orgId != null && !orgId.isEmpty()) {
                spec.header("x-organizationid", orgId);
                log(INFO, "Added x-organizationid header: " + orgId);
            }
        } catch (Exception e) {
            log(INFO, "No organization ID header configured");
        }

        Response response;
        switch (method) {
            case "GET":
                response = spec.get(endpoint);
                break;
            case "POST":
                response = spec.post(endpoint);
                break;
            case "PUT":
                response = spec.put(endpoint);
                break;
            case "DELETE":
                response = spec.delete(endpoint);
                break;
            case "PATCH":
                response = spec.patch(endpoint);
                break;
            default:
                log(ERROR, "Unsupported HTTP method was passed as parameter: " + method);
                throw new IllegalArgumentException("Unsupported HTTP method: " + method);
        }
        RequestLogger.responseLogging(response);

        return response;
    }

    public String buildCompleteUrl() {
        StringBuilder urlBuilder = new StringBuilder();

        // Add base URI
        if (baseUri == null) {
            urlBuilder.append(EnvironmentConfigUtils.getValue(EnvironmentProperties.BASEURL));
        } else {
            urlBuilder.append(baseUri);
        }

        // Add base path
        if (basePath != null) {
            if (!basePath.startsWith("/")) {
                urlBuilder.append("/");
            }
            urlBuilder.append(basePath);
        }

        // Add endpoint and replace path parameters
        if (endpoint != null) {
            String processedEndpoint = endpoint;

            // Replace path parameter placeholders with actual values
            if (pathParams != null && !pathParams.isEmpty()) {
                for (Map.Entry<String, String> entry : pathParams.entrySet()) {
                    processedEndpoint = processedEndpoint.replace("{" + entry.getKey() + "}", entry.getValue());
                }
            }

            if (!processedEndpoint.isEmpty() && !urlBuilder.toString().endsWith("/") && !processedEndpoint.startsWith("/")) {
                urlBuilder.append("/");
            }
            urlBuilder.append(processedEndpoint);
        }

        // Add query parameters
        if (queryParams != null && !queryParams.isEmpty()) {
            urlBuilder.append("?");
            boolean first = true;
            for (Map.Entry<String, String> entry : queryParams.entrySet()) {
                if (!first) {
                    urlBuilder.append("&");
                }
                urlBuilder.append(entry.getKey()).append("=").append(entry.getValue());
                first = false;
            }
        }

        return urlBuilder.toString();
    }

    private void setHTTP1_0Config(boolean forceHTTP1_0) {
        RestAssured.reset();
        if (forceHTTP1_0) {
            RestAssured.config = RestAssured.config()
                    .httpClient(HttpClientConfig.httpClientConfig()
                            .setParam("http.protocol.version", HttpVersion.HTTP_1_0));
        }
    }

    /**
     * Apply authentication based on environment configuration
     */
    private void applyEnvironmentAuthentication(RequestSpecification spec) {
        try {
            String authType = EnvironmentConfigUtils.getValue(EnvironmentProperties.AUTHTYPE).toLowerCase();
            log(INFO, "Applying authentication type: " + authType);

            switch (authType) {
                case "remedycustom":
                    // Custom authentication for Remedy Admin API
                    String bearerToken = EnvironmentConfigUtils.getValue(EnvironmentProperties.BEARERTOKEN);
                    String authHeader = EnvironmentConfigUtils.getValue(EnvironmentProperties.AUTHHEADER);
                    String appModule = EnvironmentConfigUtils.getValue(EnvironmentProperties.APPLICATIONMODULE);

                    // Add custom headers as per curl example
                    spec.header(authHeader, bearerToken); // "Autorization" header (note the typo)
                    spec.header("x-application-module", appModule);

                    log(INFO, "Applied Remedy custom authentication");
                    log(INFO, "Auth header: " + authHeader);
                    log(INFO, "Application module: " + appModule);
                    log(INFO, "Token starts with: " + bearerToken.substring(0, Math.min(20, bearerToken.length())) + "...");
                    break;

                case "bearer":
                    String standardBearerToken = EnvironmentConfigUtils.getValue(EnvironmentProperties.BEARERTOKEN);
                    String authPrefix = EnvironmentConfigUtils.getValue(EnvironmentProperties.AUTHPREFIX);
                    String standardAuthHeader = authPrefix + " " + standardBearerToken;
                    spec.header("Authorization", standardAuthHeader);
                    log(INFO, "Applied Bearer token authentication with prefix: " + authPrefix);
                    log(INFO, "Token starts with: " + standardBearerToken.substring(0, Math.min(20, standardBearerToken.length())) + "...");
                    break;

                case "basic":
                    String username = EnvironmentConfigUtils.getValue(EnvironmentProperties.USERNAME);
                    String password = EnvironmentConfigUtils.getValue(EnvironmentProperties.PASSWORD);
                    spec.auth().preemptive().basic(username, password);
                    break;

                case "oauth2":
                case "oauth 2.0":
                    // For OAuth2, we might need to get a token first, but for now use client credentials
                    String clientId = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTID);
                    String clientSecret = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTSECRET);
                    spec.auth().preemptive().basic(clientId, clientSecret);
                    break;

                case "apikey":
                    String apiKey = EnvironmentConfigUtils.getValue(EnvironmentProperties.APIKEY);
                    spec.header("Authorization", "Bearer " + apiKey);
                    break;

                default:
                    // Fallback to basic auth with client credentials
                    if (headers == null || !headers.containsKey("Authorization")) {
                        String fallbackClientId = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTID);
                        String fallbackClientSecret = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTSECRET);
                        spec.auth().preemptive().basic(fallbackClientId, fallbackClientSecret);
                    }
                    break;
            }
        } catch (Exception e) {
            log(ERROR, "Failed to apply environment authentication: " + e.getMessage());
            // Fallback to basic auth with client credentials if available
            try {
                String fallbackClientId = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTID);
                String fallbackClientSecret = EnvironmentConfigUtils.getValue(EnvironmentProperties.CLIENTSECRET);
                spec.auth().preemptive().basic(fallbackClientId, fallbackClientSecret);
            } catch (Exception fallbackException) {
                log(ERROR, "Fallback authentication also failed: " + fallbackException.getMessage());
            }
        }
    }
}