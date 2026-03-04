package com.automation.testdata;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads TestData from JSON files in the classpath (src/main/resources/testdata/).
 * Integrates with TestNG @DataProvider by returning Object[][] arrays.
 */
public class TestDataProvider {

    private static final Gson gson = new Gson();

    /**
     * Load a single TestData from a JSON file on the classpath.
     * @param resourcePath e.g. "testdata/smart_tank_589.json"
     */
    public static TestData load(String resourcePath) {
        try (InputStream is = TestDataProvider.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (is == null) {
                throw new RuntimeException("Test data file not found: " + resourcePath);
            }
            return gson.fromJson(new InputStreamReader(is, StandardCharsets.UTF_8), TestData.class);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data: " + resourcePath, e);
        }
    }

    /**
     * Load multiple TestData files and return as Object[][] for @DataProvider.
     * @param resourcePaths list of classpath paths to JSON files
     */
    public static Object[][] loadAsDataProvider(String... resourcePaths) {
        List<Object[]> data = new ArrayList<>();
        for (String path : resourcePaths) {
            data.add(new Object[]{load(path)});
        }
        return data.toArray(new Object[0][]);
    }
}
