package tests;

import org.testng.annotations.Test;
import static org.awaitility.Awaitility.await;
import static java.util.concurrent.TimeUnit.SECONDS;
import java.util.concurrent.TimeUnit;

public class AsyncTest {

    // Variabila pe care o monitorizăm
    private static boolean isUserActive = false;

    @Test
    public void testAsyncVariableChange() {
        // 1. Pornim un proces asincron (simulare server lent)
        // Acest thread rulează în paralel cu testul nostru
        new Thread(() -> {
            try {
                Thread.sleep(3000); // Simulăm procesare de 3 secunde
                isUserActive = true;
                System.out.println("DEBUG: Statusul utilizatorului a fost actualizat la TRUE!");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        // 2. Așteptăm inteligent schimbarea stării
        System.out.println("Start Awaitility: Așteptăm ca userul să devină activ...");

        await()
                .atMost(5, SECONDS) // Timp maxim de așteptare
                .pollInterval(500, TimeUnit.MILLISECONDS) // Verificăm la fiecare 0.5s
                .until(() -> isUserActive == true); // Condiția de ieșire

        System.out.println("Succes: Test trecut! Userul este activ.");
    }
}