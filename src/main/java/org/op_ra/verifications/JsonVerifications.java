package org.op_ra.verifications;

import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;
import java.util.List;
import java.util.Map;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.op_ra.enums.LogType.ERROR;
import static org.op_ra.reports.FrameworkLogger.log;


public class JsonVerifications {

    public static void assertResponseIsValidJsonArray(SoftAssert softAssert, Response response) {
        try {
            List<Object> jsonArray = response.jsonPath().getList("$");
            softAssert.assertTrue(jsonArray != null,
                    "Response should be a JSON array, but parsing returned null");

        } catch (Exception e) {
            softAssert.fail("Response is not valid JSON array: " + e.getMessage());
            log(ERROR, "Error parsing JSON response: " + e.getMessage());
        }
    }

    public static void assertJsonArrayNotEmpty(SoftAssert softAssert, Response response) {
        assertJsonArrayNotEmpty(softAssert, response, "$");
    }

    public static void assertJsonArrayNotEmpty(SoftAssert softAssert, Response response, String jsonPath) {
        try {
            List<Object> jsonArray = response.jsonPath().getList(jsonPath);
            softAssert.assertFalse(jsonArray.isEmpty(),
                    "JSON array at path '" + jsonPath + "' should not be empty");

        } catch (Exception e) {
            softAssert.fail("Failed to validate JSON array content at path '" + jsonPath + "': " + e.getMessage());
            log(ERROR, "Error validating JSON array at path '" + jsonPath + "': " + e.getMessage());
        }
    }

    public static void assertJsonSchema(SoftAssert softAssert, Response response, String schemaPath) {
        try {
            response.then().assertThat().body(matchesJsonSchemaInClasspath(schemaPath));

        } catch (Exception e) {
            softAssert.fail("JSON Schema validation failed for schema: " + schemaPath + ". Error: " + e.getMessage());
            log(ERROR, "Error validating JSON schema: " + e.getMessage());
        }
    }

    public static void assertJsonArraySchema(SoftAssert softAssert, Response response, String schemaPath) {
        try {
            assertResponseIsValidJsonArray(softAssert, response);
            assertJsonArrayNotEmpty(softAssert, response);
            assertJsonSchema(softAssert, response, schemaPath);

        } catch (Exception e) {
            softAssert.fail("JSON Array Schema validation failed for schema: " + schemaPath + ". Error: " + e.getMessage());
            log(ERROR, "Error validating JSON array schema: " + e.getMessage());
        }
    }

    public static void assertJsonArraySchemaAllowEmpty(SoftAssert softAssert, Response response, String schemaPath) {
        try {
            assertResponseIsValidJsonArray(softAssert, response);
            assertJsonSchema(softAssert, response, schemaPath);
        } catch (Exception e) {
            softAssert.fail("JSON Array Schema validation failed for schema: " + schemaPath + ". Error: " + e.getMessage());
        }
    }
}
