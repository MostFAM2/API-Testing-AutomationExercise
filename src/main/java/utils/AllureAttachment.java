package utils;

import io.qameta.allure.Attachment;

/**
 * Utility class for attaching data to Allure reports.
 */
public class AllureAttachment
{

    /**
     * Attach API response as plain text to the Allure report.
     *
     * @param name     Custom name for the attachment
     * @param response Response string to attach
     * @return The response string
     */
    @Attachment(value = "{name}", type = "text/plain")
    public static String attachResponse(String name, String response) {
        return response;
    }
}