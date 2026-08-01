package dtos;

import com.google.gson.annotations.SerializedName;

/**
 * DTO representing a user object.
 * Only @SerializedName kept where JSON key differs from Java field name.
 */
public class User
{

    private int id;
    private String name;
    private String email;
    private String title;

    @SerializedName("birth_date")
    private String birthDate;

    @SerializedName("birth_month")
    private String birthMonth;

    @SerializedName("birth_year")
    private String birthYear;

    private String firstname;
    private String lastname;
    private String company;
    private String address1;
    private String address2;
    private String country;
    private String zipcode;
    private String state;
    private String city;

    @SerializedName("mobile_number")
    private String mobileNumber;

    // ==================== Getters (only what we assert) ====================

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getEmail()
    {
        return email;
    }
}