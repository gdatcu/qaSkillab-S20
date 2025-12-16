package tests;

import org.testng.annotations.Test;
import utils.ApiPoller;

public class RetrieveTokenStatusTest {
    @Test
    public void testRetrieveTokenStatus() {
        // 1. Pregătire date (ex: emailul utilizatorului înregistrat)
        String userEmail = "user_1765521035557@example.com";
        String apiKey = "c75d6a2c7d143d0d8349229882e48056649a1cfa0f59a618ff8bf0d52409a6ec";

        // 2. Așteptăm statusul "success" folosind ApiPoller pe endpoint-ul valid
        String statusUrl = "https://test.hapifyme.com/api/user/retrieve_token.php?username_or_email=" + userEmail;
        ApiPoller.pollForStatus(statusUrl, "success", apiKey);

        // 3. Verificăm rezultatul final
        // ...
    }
}
