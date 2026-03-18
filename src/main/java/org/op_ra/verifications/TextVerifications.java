package org.op_ra.verifications;

import org.testng.asserts.SoftAssert;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TextVerifications {

    public static void containsText(SoftAssert softAssert, String responseBody, String expectedValue) {
        softAssert.assertTrue(responseBody.toLowerCase().contains(expectedValue.toLowerCase()), "Response body:  " +
                responseBody + " does not contain expected value: " + expectedValue);
    }

    public static void matchText(SoftAssert softAssert, String responseBody, String expectedValue) {
        softAssert.assertEquals(responseBody, expectedValue, "Response body:  " +
                responseBody + " does not match expected value: " + expectedValue);
    }

    public static void matchesExceptionPattern(SoftAssert softAssert, String responseBody, String regex) {
        boolean matches = responseBody.matches(regex);
        softAssert.assertTrue(matches, "Response body does not match expected exception pattern. " +
                "Expected pattern: " + regex + " in response: " + responseBody);
    }

    public static void containsAll(SoftAssert softAssert, String responseBody, String... values) {
        for (String value : values) {
            softAssert.assertTrue(responseBody.toLowerCase().contains(value.toLowerCase()),
                    "Response body does not contain expected value: " + value);
        }
    }

    public static void containsTextAsList(SoftAssert softAssert, String responseBody, String expectedValue) {
        List<String> responseList = Arrays.asList(responseBody.split(","));
        List<String> expectedList = Arrays.asList(expectedValue.split(","));
        Set<String> responseSet = new HashSet<>(responseList);
        Set<String> actualSet = new HashSet<>(expectedList);

        softAssert.assertEquals(responseSet, actualSet, "Actual API response and expected are not equals. Expected: " + expectedList + " actual: " + responseList);
    }
}
