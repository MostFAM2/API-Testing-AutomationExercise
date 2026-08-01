package dtos;

/**
 * DTO for GET /api/getUserDetailByEmail response.
 */
public class UserDetailResponse
{
    private int responseCode;
    private User user;

    public int getResponseCode()
    {
        return responseCode;
    }

    public User getUser()
    {
        return user;
    }
}