package dtos;

import java.util.List;

/**
 * DTO for GET /api/brandsList response.
 */
public class BrandsResponse
{
    private int responseCode;
    private List<Brand> brands;

    public int getResponseCode()
    {
        return responseCode;
    }

    public List<Brand> getBrands()
    {
        return brands;
    }
}