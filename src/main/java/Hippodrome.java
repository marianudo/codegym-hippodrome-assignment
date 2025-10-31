import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Hippodrome {
    private static final Logger logger = LoggerFactory.getLogger(Hippodrome.class);

    private final List<Horse> horses;
    /*
     Not needed, the encoder pattern in the configuration will take care of this
     private static final String FORMATTED_DATE_TIME;

      static {
          LocalDateTime currentDateTime = LocalDateTime.now();
          final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
          FORMATTED_DATE_TIME = currentDateTime.format(formatter);

      }

      public static void main(String[] args) {
        logger.info("Current time: {}", FORMATTED_DATE_TIME);
      }
    */

    public Hippodrome(List<Horse> horses) {
        if (horses == null) {
            logger.error("Horses list is null");
            throw new IllegalArgumentException("Horses cannot be null.");
        } else if (horses.isEmpty()) {
            logger.error("Horses list is empty");
            throw new IllegalArgumentException("Horses cannot be empty.");
        }
        this.horses = horses;
        logger.debug("Created a Hippodrome with [{}] horses", horses.size());
    }

    public List<Horse> getHorses() {
        return Collections.unmodifiableList(horses);
    }
    public void move() {
        horses.forEach(Horse::move);
    }

    public Horse getWinner() {
        return horses.stream()
                .max(Comparator.comparing(Horse::getDistance))
                .get();
    }
}
