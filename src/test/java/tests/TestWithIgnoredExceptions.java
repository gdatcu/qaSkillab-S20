package tests;

import org.testng.annotations.Test;

import static org.awaitility.Awaitility.await;
import static java.util.concurrent.TimeUnit.SECONDS;

public class TestWithIgnoredExceptions {
    
    private String getEmailFromApi() {
        // TODO: Replace with actual API call to get the email
        // This is a mock implementation that returns a test email
        // In a real scenario, you would make an HTTP request to your API here
        return "test@example.com";
    }
    
    @Test
    public void testWithIgnoredExceptions() {
        // Așteptăm ca un endpoint să returneze date valide
        await()
                .atMost(10, SECONDS)
                .ignoreException(NullPointerException.class) // Ignorăm erorile de pointer nul
                .ignoreException(AssertionError.class)       // Ignorăm erorile de aserțiune (TestNG/JUnit)
                .untilAsserted(() -> {
                    // Cod care poate crăpa temporar
                    String email = getEmailFromApi();
                    // Dacă getEmailFromApi() returnează null, linia de mai jos ar da eroare
                    if (!email.contains("@")) {
                        throw new AssertionError("Email invalid încă");
                    }
                });
    }
}
