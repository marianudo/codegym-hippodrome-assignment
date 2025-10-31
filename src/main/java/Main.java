import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Hippodrome.class);

    // This is not needed. The encoder's pattern (set in the logback.xml configuration file)
    // already defines that fixed part of the log if properly set.
    // There's no need to hard-code it into Java.
    /*
    private static final String formattedDateTime;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    static {
        LocalDateTime currentDateTime = LocalDateTime.now();
        formattedDateTime = currentDateTime.format(formatter);
    }
     */

    public static void main(String[] args) throws Exception {
        List<Horse> horses = List.of(
                new Horse("Houdini", 2.4),
                new Horse("Comanche", 2.5),
                new Horse("Ranger", 2.6),
                new Horse("Elvis", 2.7),
                new Horse("Yoda", 2.8),
                new Horse("Pegasus", 2.9),
                new Horse("Shelby", 3)
        );
        Hippodrome hippodrome = new Hippodrome(horses);
        // No need to instantiate a logger here; we already have it at class level
        // Logger logger = LoggerFactory.getLogger(Main.class);

        // Calculate the number of participants instead of hardcoding it,
        // so this log is still valid even if we add or remove any
        logger.info("Start of the race. Number of participants: {}", horses.size());

        for (int i = 0; i < 100; i++) {
            hippodrome.move();
            watch(hippodrome);
            TimeUnit.MILLISECONDS.sleep(200);
        }

        String winnerName = hippodrome.getWinner().getName();
        // System.out.println(String.format("The winner is %s!", winnerName));
        // Log the actual winner instead of a hardcoded one
        logger.info("INFO Main: End of the race. Winner: {}", winnerName);
    }

    private static void watch(Hippodrome hippodrome) throws Exception {
        hippodrome.getHorses().stream()
                .map(horse -> ".".repeat((int) horse.getDistance()) + horse.getName())
                .forEach(System.out::println);
        System.out.println("\n".repeat(10));
    }
}
