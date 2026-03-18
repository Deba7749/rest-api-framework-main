package org.op_ra.listeners;

import org.op_ra.annotations.Environment;
import org.op_ra.enums.ConfigProperties;
import org.op_ra.utils.EnvironmentConfigUtils;
import org.op_ra.utils.PropertyUtils;
import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

/**
 * TestNG listener that handles environment switching based on @Environment annotations.
 * This listener is responsible for setting the appropriate environment before test execution
 * and resetting it afterward.
 */
public class EnvironmentListener implements IInvokedMethodListener {

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            // Check for method-level environment annotation
            Environment methodEnv = method.getTestMethod().getConstructorOrMethod().getMethod()
                    .getAnnotation(Environment.class);


            if (methodEnv != null) {
                ConfigProperties configProperty = ConfigProperties.valueOf(methodEnv.value().toUpperCase());
                String env = PropertyUtils.getValue(configProperty);
                // Switch to the specified environment
                EnvironmentConfigUtils.switchEnvironment(env);
            } else {
                // Check for class-level environment annotation
                Environment classEnv = method.getTestMethod().getConstructorOrMethod().getDeclaringClass()
                        .getAnnotation(Environment.class);

                if (classEnv != null) {
                    ConfigProperties configProperty = ConfigProperties.valueOf(classEnv.value().toUpperCase());
                    String env = PropertyUtils.getValue(configProperty);
                    // Switch to the specified environment
                    EnvironmentConfigUtils.switchEnvironment(env);
                }
            }
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            // Reset to default environment after method execution
            EnvironmentConfigUtils.resetEnvironment();
        }
    }
}