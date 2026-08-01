package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

/**
 * Unified JSON utility class.
 * Handles: file reading, serialization, deserialization, HTML extraction, and test data loading.
 */
public class JsonReader
{

    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    private static final String TEST_DATA_PATH = "src/main/resources/testData/";
    private static final String EXPECTED_RESPONSES_PATH = "src/main/resources/testData/expectedResponses/";

    // ==================== Core JSON Operations ====================

    /**
     * Deserialize a JSON string to a Java object.
     */
    public static <T> T fromJson(String jsonString, Class<T> clazz)
    {
        try
        {
            return gson.fromJson(jsonString, clazz);
        } catch (JsonSyntaxException e) {
            System.err.println("Failed to parse JSON. Raw: " + jsonString);
            throw new RuntimeException("Failed to parse JSON to " + clazz.getSimpleName(), e);
        }
    }

    /**
     * Serialize a Java object to JSON string.
     */
    public static String toJson(Object object)
    {
        return gson.toJson(object);
    }

    // ==================== File Reading ====================

    /**
     * Read a file and return its content as String.
     */
    private static String readFileAsString(String filePath)
    {
        try
        {
            return new String(Files.readAllBytes(Paths.get(filePath)));
        } catch (IOException e)
        {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }

    /**
     * Read a JSON file from testData folder and deserialize to given class.
     */
    public static <T> T readTestData(String fileName, Class<T> clazz)
    {
        String jsonString = readFileAsString(TEST_DATA_PATH + fileName);
        return fromJson(jsonString, clazz);
    }

    /**
     * Read a JSON file from testData folder and return as Map (for form params).
     */
    public static Map<String, String> readTestDataAsMap(String fileName)
    {
        String jsonString = readFileAsString(TEST_DATA_PATH + fileName);
        return fromJson(jsonString, Map.class);
    }

    /**
     * Read an expected response JSON file.
     */
    public static <T> T readExpectedResponse(String fileName, Class<T> clazz)
    {
        String jsonString = readFileAsString(EXPECTED_RESPONSES_PATH + fileName);
        return fromJson(jsonString, clazz);
    }

    // ==================== Response Cleaning ====================

    /**
     * Extract JSON from an HTML-wrapped API response.
     * Removes <html>, <body>, and any other HTML tags.
     */
    public static String extractJson(String rawResponse)
    {
        if (rawResponse == null || rawResponse.isEmpty()) {
            return rawResponse;
        }
        return rawResponse
                .replaceAll("(?i)<html>", "")
                .replaceAll("(?i)</html>", "")
                .replaceAll("(?i)<body>", "")
                .replaceAll("(?i)</body>", "")
                .replaceAll("<[^>]*>", "")
                .trim();
    }
}