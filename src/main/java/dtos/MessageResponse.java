package dtos;

/**
 * Generic DTO for simple {responseCode, message} API responses.
 * Used across multiple endpoints.
 */
public class MessageResponse
{
    private int responseCode;
    private String message;

    public int getResponseCode()
    {
        return responseCode;
    }

    public String getMessage()
    {
        return message;
    }
}