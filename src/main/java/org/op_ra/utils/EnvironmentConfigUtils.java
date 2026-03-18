package org.op_ra.utils;

import org.op_ra.enums.EnvironmentProperties;
import org.op_ra.exceptions.PropertyFileUsageException;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

import static org.op_ra.constants.FrameworkConstants.getConfigFilePath;
import static org.op_ra.enums.LogType.ERROR;
import static org.op_ra.enums.LogType.INFO;
import static org.op_ra.reports.FrameworkLogger.log;

/**
 * Utility class for managing multiple environment configurations.
 * This class loads and provides access to environment-specific properties.
 */
public class EnvironmentConfigUtils {

    private static final Map<String, Map<String, String>> ENV_CONFIG_MAP = new HashMap<>();
    private static final ThreadLocal<String> CURRENT_ENV = new ThreadLocal<>();

    static {
        try {
            // Load additional environments
            loadEnvironment("remedy_admin");
        } catch (IOException e) {
            log(ERROR, "Failed to load environment configurations: " + e.getMessage());
            System.exit(0);
        }
    }

    private EnvironmentConfigUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Loads an environment configuration from the specified file.
     *
     * @param envName The environment name (used as file prefix)
     * @throws IOException If the file cannot be read
     */
    private static void loadEnvironment(String envName) throws IOException {
        try (FileInputStream file = new FileInputStream(getConfigFilePath(envName))) {
            log(INFO, "Loading environment configuration from " + getConfigFilePath(envName));

            Properties properties = new Properties();
            properties.load(file);

            Map<String, String> configMap = new HashMap<>();
            for (String key : properties.stringPropertyNames()) {
                configMap.put(key.toLowerCase(), properties.getProperty(key).trim());
            }

            ENV_CONFIG_MAP.put(envName, configMap);
        }
    }

    /**
     * Switches the current thread to use the specified environment.
     *
     * @param envName The environment name to switch to
     * @throws PropertyFileUsageException If the environment is not loaded
     */
    public static void switchEnvironment(String envName) {
        if (!ENV_CONFIG_MAP.containsKey(envName)) {
            log(ERROR, "Environment '" + envName + "' is not loaded");
            throw new PropertyFileUsageException("Environment '" + envName + "' is not loaded");
        }
        CURRENT_ENV.set(envName);
        log(INFO, "Switched to environment: " + envName);
    }

    /**
     * Gets the value for the specified property key in the current environment.
     *
     * @param key The configuration property key
     * @return The value for the specified key
     * @throws PropertyFileUsageException If the key is not found
     */
    public static String getValue(EnvironmentProperties key) {
        String currentEnv = CURRENT_ENV.get();
        String keyName = key.name().toLowerCase();
        Map<String, String> currentConfig = ENV_CONFIG_MAP.get(currentEnv);

        if (Objects.isNull(currentConfig) || Objects.isNull(currentConfig.get(keyName))) {
            log(ERROR, "Property '" + key + "' not found in environment '" + currentEnv + "'");
            throw new PropertyFileUsageException("Property '" + key + "' not found in environment '" + currentEnv + "'");
        }

        return currentConfig.get(keyName);
    }

    /**
     * Gets the current environment name.
     *
     * @return The current environment name
     */
    public static String getCurrentEnvironment() {
        return CURRENT_ENV.get();
    }

    public static void resetEnvironment() {
        CURRENT_ENV.remove();
    }
}