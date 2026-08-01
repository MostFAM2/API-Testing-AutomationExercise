package dtos;

/**
 * DTO representing a single product.
 */
public class Product
{

    private int id;
    private String name;
    private String price;
    private String brand;

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getPrice()
    {
        return price;
    }

    public String getBrand()
    {
        return brand;
    }
}