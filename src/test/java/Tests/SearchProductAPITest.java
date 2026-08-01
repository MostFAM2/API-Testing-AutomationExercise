package Tests;

import dtos.MessageResponse;
import dtos.ProductsResponse;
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
 * Test class for /api/searchProduct endpoint.
 * Covers API 5 (valid search) and API 6 (missing parameter) test cases.
 * Uses JSON files for both request data and expected responses.
 */

@Feature("Search Product API")
public class SearchProductAPITest extends BaseTest
{

    // ==================== Configuration ====================
    private static final String BASE_URL = PropertiesReader.getConfigProperty("base.url");
    private static final String ENDPOINT = PropertiesReader.getConfigProperty("api.searchProduct");

    private static final String SEPARATOR = "\n=============================================================\n";


    // ==================== API 5: POST To Search Product (valid) ====================
    @Test(description = "API 5: POST To Search Product - Verify 200 and products returned")
    @Description("Verify POST /api/searchProduct with valid search_product returns 200 and results")
    @Severity(SeverityLevel.CRITICAL)
    public void testSearchProductWithValidParam()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 5 - POST Search Product (with search_product)");
        System.out.println(SEPARATOR);

        // --- Step 1: Load request data from JSON file ---
        Map<String, String> requestData = JsonReader.readTestDataAsMap("searchProductRequest.json");

        System.out.println("\n  >>> REQUEST DATA (from JSON file) <<<");
        System.out.println(JsonReader.toJson(requestData));

        // --- Step 2: Send POST request ---
        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/x-www-form-urlencoded")
                .formParam("search_product", requestData.get("search_product"))
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 3: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 5 - Description", response.asPrettyString());

        // --- Step 4: Clean & Deserialize actual response ---
        String cleanJson               = JsonReader.extractJson(response.asString());
        ProductsResponse actualResponse = JsonReader.fromJson(cleanJson, ProductsResponse.class);

        // --- Step 5: Load expected response from JSON file ---
        ProductsResponse expectedResponse = JsonReader.readExpectedResponse("searchProductValidResponse.json", ProductsResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 6: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertNotNull(actualResponse.getProducts(), "Products list should NOT be null");

        Assert.assertFalse(actualResponse.getProducts().isEmpty(), "Products list should NOT be empty");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 6: POST To Search Product (missing param) ====================
    @Test(description = "API 6: POST To Search Product without parameter - Verify 400")
    @Description("Verify POST /api/searchProduct without search_product returns 400 Bad Request")
    @Severity(SeverityLevel.NORMAL)
    public void testSearchProductWithoutParam()
    {

        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 6 - POST Search Product (without search_product)");
        System.out.println(SEPARATOR);

        // --- Step 1: Send POST request without param ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 6 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("searchMissingParamResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }
}