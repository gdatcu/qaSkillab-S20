package tests;

import org.testng.annotations.Test;
import static org.awaitility.Awaitility.await;
import static java.util.concurrent.TimeUnit.SECONDS;
import static io.restassured.RestAssured.given;

public class ApiDelayTest {

    @Test
    public void testHttpBinDelay() {
        System.out.println("Start request cu delay...");

        await()
                .alias("Așteptare răspuns httpbin")
                .atMost(10, SECONDS)
                .pollInterval(1, SECONDS)
                .untilAsserted(() -> {
                    given()
                            .baseUri("https://httpbin.org")
                            .when()
                            .get("/delay/5") // Serverul face sleep 5s
                            .then()
                            .statusCode(200);
                });

        System.out.println("Răspuns primit!");
    }
}