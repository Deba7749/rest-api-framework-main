package org.op_ra.requestbuilder;

import io.restassured.response.Response;
import org.op_ra.enums.ConfigProperties;
import org.op_ra.reports.ExtentLogger;
import org.op_ra.utils.PropertyUtils;

import static org.op_ra.enums.LogType.INFO;
import static org.op_ra.reports.FrameworkLogger.log;
import static org.op_ra.utils.PropertyUtils.getValue;

public class RequestLogger {


    public static void responseLogging(Response response) {
        if (getValue(ConfigProperties.LOGRESPONSE).equalsIgnoreCase("Yes")) {
            log(INFO, "Received response with status code: " + response.getStatusCode());
            ExtentLogger.log("Received response with status code: " + response.getStatusCode());

            log(INFO, "Response Time : " + response.getTime() + " (ms)");
            ExtentLogger.log("Response Time : " + response.getTime() + " (ms)");

            log(INFO, "Response Headers: " + response.getHeaders().asList());
            ExtentLogger.log("Response Headers:");
            ExtentLogger.logHeaders(response.getHeaders().asList());

            log(INFO, "Response Body : " + response.asString());
            ExtentLogger.log("Response Body is: ");
            ExtentLogger.logXml(response.asPrettyString());
        }
    }

    public static String formEndpoint(String endpoint, String... params) {
        String fullEndpoint = PropertyUtils.getValue(ConfigProperties.BASEURL) + String.format(endpoint, (Object[]) params);
        log(INFO, "Requesting GET endpoint - " + fullEndpoint);
        ExtentLogger.log("Requesting GET endpoint - " + fullEndpoint);
        return fullEndpoint;
    }
}
