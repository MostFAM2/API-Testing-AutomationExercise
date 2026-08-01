package Tests;

import dtos.MessageResponse;
import dtos.UserDetailResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.AllureAttachment;
import utils.JsonReader;
import utils.PropertiesReader;

import java.util.Map;

import static io.restassured.RestAssured.given;

/**
 * Test class for User Account APIs.
 * Uses JSON files for request data and expected responses.
 * Covers API 11 (Create), API 12 (Delete), API 13 (Update), API 14 (Get User Detail).
 */

@Feature("User Account API")
public class UserAccountAPITest extends BaseTest
{
    // ==================== Configuration ====================
    private static final String BASE_URL          = PropertiesReader.getConfigProperty("base.url");
    private static final String CREATE_ENDPOINT   = PropertiesReader.getConfigProperty("api.createAccount");
    private static final String DELETE_ENDPOINT   = PropertiesReader.getConfigProperty("api.deleteAccount");
    private static final String UPDATE_ENDPOINT   = PropertiesReader.getConfigProperty("api.updateAccount");
    private static final String GET_USER_ENDPOINT = PropertiesReader.getConfigProperty("api.getUserDetailByEmail");

    private static final String SEPARATOR = "\n=============================================================\n";

    // Unique email per run to avoid conflicts
    private static final String TEST_EMAIL    = "testuser" + System.currentTimeMillis() + "@example.com";
    private static final String TEST_PASSWORD = "Test@123";


    // ==================== API 11: POST Create User Account ====================
    @Test(priority = 1, description = "API 11: POST Create User Account - Verify 201 User created")
    @Description("Verify POST /api/createAccount creates a new user and returns 201")
    @Severity(SeverityLevel.BLOCKER)
    public void testCreateUserAccount()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 11 - POST Create User Account");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("createUserRequest.json");

        // Override email & password with dynamic unique values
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
                .post(CREATE_ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 11 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("createUserResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(),"Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }

    // ==================== API 14: GET User Detail by Email ====================
    @Test(priority = 2, description = "API 14: GET User Detail by Email - Verify 200")
    @Description("Verify GET /api/getUserDetailByEmail returns 200 and correct user details")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetUserDetailByEmail()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 14 - GET User Detail by Email");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Step 1: Send GET request with email query param ---
        Response response = given()
                .baseUri(BASE_URL)
                .queryParam("email", TEST_EMAIL)
                .when()
                .get(GET_USER_ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 14 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson               = JsonReader.extractJson(response.asString());
        UserDetailResponse actualResponse = JsonReader.fromJson(cleanJson, UserDetailResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        UserDetailResponse expectedResponse = JsonReader.readExpectedResponse("getUserDetailResponse.json", UserDetailResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertNotNull(actualResponse.getUser(),"User object should NOT be null");

        Assert.assertEquals(actualResponse.getUser().getEmail(), TEST_EMAIL,"Email should match the requested email");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 13: PUT Update User Account ====================
    @Test(priority = 3, description = "API 13: PUT Update User Account - Verify 200 User updated")
    @Description("Verify PUT /api/updateAccount updates user and returns 200")
    @Severity(SeverityLevel.CRITICAL)
    public void testUpdateUserAccount()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 13 - PUT Update User Account");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("updateUserRequest.json");

        // Override email & password to match the created user
        requestData.put("email", TEST_EMAIL);
        requestData.put("password", TEST_PASSWORD);

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Step 2: Send PUT request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .put(UPDATE_ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 13 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("updateAccountResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(),"Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 12: DELETE User Account ====================
    @Test(priority = 4, description = "API 12: DELETE User Account - Verify 200 Account deleted")
    @Description("Verify DELETE /api/deleteAccount deletes user and returns 200")
    @Severity(SeverityLevel.BLOCKER)
    public void testDeleteUserAccount()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 12 - DELETE User Account");
        System.out.println("  Email: " + TEST_EMAIL);
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("deleteUserRequest.json");

        // Override email & password to match the created user
        requestData.put("email", TEST_EMAIL);
        requestData.put("password", TEST_PASSWORD);

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Step 2: Send DELETE request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParams(requestData)
                .when()
                .delete(DELETE_ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 12 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("deleteAccountResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(),expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }
}