package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static java.util.concurrent.TimeUnit.SECONDS;
import static org.awaitility.Awaitility.await;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class RetrieveConfirmationTokenAsyncTest {
    @Test
    public void testRetrieveConfirmationTokenAsync() {
        // 1. Setup: Datele necesare (presupunem că le avem de la un pas anterior de Register)
        String apiKey = "c75d6a2c7d143d0d8349229882e48056649a1cfa0f59a618ff8bf0d52409a6ec";
        String email = "user_1765521035557@example.com";

        System.out.println("Începem căutarea token-ului pentru: " + email);

        // 2. Awaitility Polling
        await()
                .atMost(10, SECONDS) // Renunțăm după 10 secunde
                .pollInterval(1, SECONDS) // Verificăm în fiecare secundă
                .untilAsserted(() -> {

                    given()
                            .baseUri("https://test.hapifyme.com/api")
                            .header("Authorization", apiKey) // Auth conform documentației
                            .queryParam("username_or_email", email) // Parametru obligatoriu
                            .log()
                            .all()
                            .when()
                            .get("/user/retrieve_token.php")
                            .then()
                            .log()
                            .all()
                            // Aici sunt condițiile care trebuie să treacă
                            .statusCode(200)
                            .body("status", equalTo("success"))
                            // Condiția Critică: Token-ul să nu fie null
                            .body("confirmation_token", notNullValue());
                });

        System.out.println("Token-ul a fost generat și găsit!");
    }
}
