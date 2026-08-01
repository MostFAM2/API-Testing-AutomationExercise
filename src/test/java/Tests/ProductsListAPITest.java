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

import static io.restassured.RestAssured.given;

/**
 * Test class for /api/productsList endpoint.
 * Covers API 1 (GET) and API 2 (POST) test cases.
 */

@Feature("Products List API")
public class ProductsListAPITest extends BaseTest
{

    // ==================== Configuration ====================
    private static final String BASE_URL = PropertiesReader.getConfigProperty("base.url");
    private static final String ENDPOINT = PropertiesReader.getConfigProperty("api.productsList");

    private static final String SEPARATOR = "\n=============================================================\n";


    // ==================== API 1: GET All Products List ====================
    @Test(description = "API 1: GET All Products List - Verify status 200 and products returned")
    @Description("Verify GET /api/productsList returns 200 and a non-empty products list")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllProductsList()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 1 - GET All Products List");
        System.out.println(SEPARATOR);

        // --- Step 1: Send GET request ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .get(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 1 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson              = JsonReader.extractJson(response.asString());
        ProductsResponse actualResponse = JsonReader.fromJson(cleanJson, ProductsResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        ProductsResponse expectedResponse = JsonReader.readExpectedResponse("getProductsListResponse.json", ProductsResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions - Compare actual vs expected ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(),expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertNotNull(actualResponse.getProducts(),"Products list should NOT be null");

        Assert.assertFalse(actualResponse.getProducts().isEmpty(), "Products list should NOT be empty");

        Assert.assertNotNull(actualResponse.getProducts().getFirst().getName(),"First Product Name should NOT be null");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }


    // ==================== API 2: POST To All Products List ====================
    @Test(description = "API 2: POST To All Products List - Verify 405 Method Not Supported")
    @Description("Verify POST /api/productsList returns 405 Method Not Supported")
    @Severity(SeverityLevel.NORMAL)
    public void testPostToAllProductsList()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 2 - POST To All Products List");
        System.out.println(SEPARATOR);

        // --- Step 1: Send POST request ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .post(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 2 - Description", response.asPrettyString());

        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("methodNotSupportedResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions - Compare actual vs expected ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(),"Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }
}