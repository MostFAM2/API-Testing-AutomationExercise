package dtos;

import java.util.List;

/**
 * DTO for GET /api/productsList and POST /api/searchProduct responses.
 */
public class ProductsResponse
{

    private int responseCode;
    private List<Product> products;

    public int getResponseCode()
    {
        return responseCode;
    }

    public List<Product> getProducts()
    {
        return products;
    }
}