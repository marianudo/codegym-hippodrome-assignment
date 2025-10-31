import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import static org.mockito.Mockito.*;

public class HorseTest {
    @Test
    void newHorseWithNullNameThrowsException() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> new Horse(null, 45));
        Assertions.assertEquals( "Name cannot be null.",exception.getMessage());

    }

    @ParameterizedTest
    @ValueSource(strings = {" ", "\t", "\n" })
    void newHorseWithEmptyTabNameThrowsException(String name) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class,
                () -> new Horse("", 200,500));
        Assertions.assertEquals("Name cannot be blank.", exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings = {"-", "-", "-"})
    void newHorseWithNegativeSpeedThrowsException(String name) {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> new Horse(name, -45, -200));
        Assertions.assertEquals("Speed cannot be negative.", exception.getMessage(),
            "'Speed cannot be negative.' was expected as the exception message");
        // When using the 3 arguments assertEquals method, the last one is for the AssertionError message
    }

    @Test
    void getNameReturnsName() {
        Horse horse = new Horse("Houdini", 45);
        Assertions.assertEquals("Houdini", horse.getName());
    }

    @Test
    void getSpeedReturnsSpeed() {
        Horse horse = new Horse("Houdini", 45);
        Assertions.assertEquals(45, horse.getSpeed());
    }


    @Test
    void getDistanceReturnsDistance() {
        // Test with initial distance
        Horse horse = new Horse("Houdini", 45, 200);
        Assertions.assertEquals(200, horse.getDistance());

        // Test with default distance (0)
        Horse horse2 = new Horse("Spirit", 50);
        Assertions.assertEquals(0, horse2.getDistance());
    }


    @Test
    void moveCallsGetRandomDoubleAndUpdatesDistance() {
        try (MockedStatic<Horse> mockedStatic = mockStatic(Horse.class)) {
            // Given
            double expectedRandom = 0.5;
            double initialDistance = 100;
            double speed = 10;
            double expectedDistance = initialDistance + speed * expectedRandom;

            // Setup mock for static method
            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(expectedRandom);
            Horse horse = new Horse("TestHorse", speed, initialDistance);

            // When
            horse.move();

            // Then
            mockedStatic.verify(() -> Horse.getRandomDouble(0.2, 0.9));
            Assertions.assertEquals(expectedDistance, horse.getDistance(),
                "Distance should be updated with speed * random value");
        }
    }
}
