package org.op_ra.tests.remedyadminservice;

import org.op_ra.enums.ConfigProperties;
import org.op_ra.utils.PropertyUtils;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

public class BaseTest {
    SoftAssert softAssert;
    Map<String, String> data;
    final long MAX_LIMIT = Long.parseLong(PropertyUtils.getValue(ConfigProperties.MAXLIMIT));

    @BeforeMethod
    public void setUp() {
        softAssert = new SoftAssert();
        data = new HashMap<>();
    }
}
