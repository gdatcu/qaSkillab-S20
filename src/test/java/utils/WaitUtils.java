package utils;

import java.util.concurrent.Callable;
import static org.awaitility.Awaitility.await;
import static java.util.concurrent.TimeUnit.SECONDS;

public class WaitUtils {

    // Metodă generică pentru orice condiție API
    public static void waitForCondition(String alias, Callable<Boolean> condition) {
        await()
                .alias(alias)
                .atMost(10, SECONDS)
                .pollInterval(1, SECONDS)
                .ignoreExceptions()
                .until(condition);
    }
}