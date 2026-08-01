package Tests;

import dtos.BrandsResponse;
import dtos.MessageResponse;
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
 * Test class for /api/brandsList endpoint.
 * Covers API 3 (GET) and API 4 (PUT) test cases.
 */

@Feature("Brands List API")
public class BrandsListAPITest extends BaseTest
{

    // ==================== Configuration ====================
    private static final String BASE_URL = PropertiesReader.getConfigProperty("base.url");
    private static final String ENDPOINT = PropertiesReader.getConfigProperty("api.brandsList");

    private static final String SEPARATOR = "\n=============================================================\n";


    // ==================== API 3: GET All Brands List ====================
    @Test(description = "API 3: GET All Brands List - Verify status 200 and brands returned")
    @Description("Verify GET /api/brandsList returns 200 and a non-empty brands list")
    @Severity(SeverityLevel.CRITICAL)
    public void testGetAllBrandsList()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 3 - GET All Brands List");
        System.out.println(SEPARATOR);

        // --- Step 1: Send GET request ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .get(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 3 - Description", response.asPrettyString());


        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson             = JsonReader.extractJson(response.asString());
        BrandsResponse actualResponse = JsonReader.fromJson(cleanJson, BrandsResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        BrandsResponse expectedResponse = JsonReader.readExpectedResponse("getBrandsListResponse.json", BrandsResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(), "responseCode mismatch");

        Assert.assertNotNull(actualResponse.getBrands(), "Brands list should NOT be null");

        Assert.assertFalse(actualResponse.getBrands().isEmpty(), "Brands list should NOT be empty");

        Assert.assertNotNull(actualResponse.getBrands().getFirst().getBrand(),"First Brand Name should NOT be null");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }

    // ==================== API 4: PUT To All Brands List ====================
    @Test(description = "API 4: PUT To All Brands List - Verify 405 Method Not Supported")
    @Description("Verify PUT /api/brandsList returns 405 Method Not Supported")
    @Severity(SeverityLevel.NORMAL)
    public void testPutToAllBrandsList()
    {
        System.out.println(SEPARATOR);
        System.out.println("  TEST: API 4 - PUT To All Brands List");
        System.out.println(SEPARATOR);

        // --- Step 1: Send PUT request ---
        Response response = given()
                .baseUri(BASE_URL)
                .when()
                .put(ENDPOINT)
                .then()
                .log().all()
                .extract().response();

        // --- Step 2: Print actual response ---
        System.out.println("\n  >>> ACTUAL RESPONSE <<<");
        System.out.println(response.asPrettyString());
        AllureAttachment.attachResponse("API 4 - Description", response.asPrettyString());


        // --- Step 3: Clean & Deserialize actual response ---
        String cleanJson            = JsonReader.extractJson(response.asString());
        MessageResponse actualResponse = JsonReader.fromJson(cleanJson, MessageResponse.class);

        // --- Step 4: Load expected response from JSON file ---
        MessageResponse expectedResponse = JsonReader.readExpectedResponse("methodNotSupportedResponse.json", MessageResponse.class);

        System.out.println("\n  >>> EXPECTED RESPONSE (from JSON file) <<<");
        System.out.println(JsonReader.toJson(expectedResponse));

        // --- Step 5: Assertions ---
        System.out.println("\n  >>> ASSERTIONS <<<");

        Assert.assertEquals(actualResponse.getResponseCode(), expectedResponse.getResponseCode(),"responseCode mismatch");

        Assert.assertEquals(actualResponse.getMessage(), expectedResponse.getMessage(), "Response message mismatch");

        System.out.println("  All assertions PASSED ✓");
        System.out.println(SEPARATOR);
    }
}