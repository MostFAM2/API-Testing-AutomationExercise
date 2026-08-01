package Tests;

import dtos.MessageResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.AllureAttachment;
import utils.JsonReader;
import utils.PropertiesReader;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Test class for /api/verifyLogin endpoint.
 * Covers API 7, 8, 9, 10.
 * Creates a test user before running login tests and cleans up after.
 * Uses JSON files for request data and expected responses.
 */

@Feature("Verify Login API")
public class VerifyLoginAPITest extends BaseTest
{

    // ==================== Configuration ====================
    private static final String BASE_URL          = PropertiesReader.getConfigProperty("base.url");
    private static final String ENDPOINT          = PropertiesReader.getConfigProperty("api.verifyLogin");
    private static final String CREATE_ENDPOINT   = PropertiesReader.getConfigProperty("api.createAccount");
    private static final String DELETE_ENDPOINT   = PropertiesReader.getConfigProperty("api.deleteAccount");

    private static final String SEPARATOR = "\n=============================================================\n";

    // Dynamic test user (unique per run)
    private static final String TEST_EMAIL    = "logintest" + System.currentTimeMillis() + "@example.com";
    private static final String TEST_PASSWORD = "Login@123";

    // ==================== Setup: Create test user ====================

    @BeforeClass
    public void setup()
    {
        System.out.println(SEPARATOR);
        System.out.println("  SETUP: Creating Test User for Login Tests");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("createUserRequest.json");
        requestData.put("email", TEST_EMAIL);
        requestData.put("password", TEST_PASSWORD);

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Send POST request to create user ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .post(CREATE_ENDPOINT)
                .then()
                .extract().response();

        System.out.println("\n  >>> SETUP RESPONSE <<<");
        System.out.println(response.asPrettyString());

        String cleanJson    = JsonReader.extractJson(response.asString());
        MessageResponse msg = JsonReader.fromJson(cleanJson, MessageResponse.class);
        Assert.assertEquals(msg.getResponseCode(), 201, "Setup FAILED: Could not create test user");

        System.out.println("  Setup COMPLETE ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 7: POST Verify Login (valid) ====================
    @Test(priority = 1, description = "API 7: POST Verify Login with valid details - Verify 200")
    @Description("Verify POST /api/verifyLogin with valid credentials returns 200 User exists")
    @Severity(SeverityLevel.CRITICAL)
    public void testVerifyLoginValidDetails()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 7 - Verify Login (valid details)");
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("loginValidRequest.json");
        requestData.put("email", TEST_EMAIL);
        requestData.put("password", TEST_PASSWORD);

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Step 2: Send POST request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 7 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("loginValidResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(),"Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 8: POST Verify Login (missing email) ====================
    @Test(priority = 2, description = "API 8: POST Verify Login without email - Verify 400")
    @Description("Verify POST /api/verifyLogin without email parameter returns 400 Bad Request")
    @Severity(SeverityLevel.NORMAL)
    public void testVerifyLoginMissingEmail()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 8 - Verify Login (missing email)");
        System.out.println(SEPARATOR);

        // --- Step 1: Send POST request without email ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParam("password", TEST_PASSWORD)
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 8 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("badRequestMissingParamResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 9: DELETE To Verify Login ====================
    @Test(priority = 3, description = "API 9: DELETE To Verify Login - Verify 405")
    @Description("Verify DELETE /api/verifyLogin returns 405 Method Not Supported")
    @Severity(SeverityLevel.NORMAL)
    public void testDeleteVerifyLogin()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 9 - DELETE To Verify Login");
        System.out.println(SEPARATOR);

        // --- Step 1: Send DELETE request ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .delete(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 9 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("methodNotSupportedResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 10: POST Verify Login (invalid) ====================
    @Test(priority = 4, description = "API 10: POST Verify Login with invalid details - Verify 404")
    @Description("Verify POST /api/verifyLogin with invalid credentials returns 404 User not found")
    @Severity(SeverityLevel.CRITICAL)
    public void testVerifyLoginInvalidDetails()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 10 - Verify Login (invalid details)");
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("loginInvalidRequest.json");

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Step 2: Send POST request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 10 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("loginInvalidResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }

    // ==================== Cleanup: Delete test user ====================

    @AfterClass
    public void tearDown()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEARDOWN: Deleting Test User");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("deleteUserRequest.json");
        requestData.put("email", TEST_EMAIL);
        requestData.put("password", TEST_PASSWORD);

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Send DELETE request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .delete(DELETE_ENDPOINT)
                .then()
                .extract().response();

        System.out.println("\n  >>> TEARDOWN RESPONSE <<<");
        System.out.println(response.asPrettyString());
        System.out.println("  Teardown COMPLETE ✓");
        System.out.println(SEPARATOR);
    }
}