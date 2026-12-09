import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzGameTest {
    private final List<String> result = new FizzBuzzGame().run(100);

    @Test
    void producesOneHundredItems() {
        assertEquals(100, result.size());
    }

    @Test
    void plainNumbersStayAsNumbers() {
        assertEquals("1", result.get(0));
        assertEquals("2", result.get(1));
        assertEquals("4", result.get(3));
        assertEquals("97", result.get(96));
    }

    @Test
    void followsFizzBuzzRules() {
        assertEquals("Fizz", result.get(2));
        assertEquals("Buzz", result.get(4));
        assertEquals("FizzBuzz", result.get(14));
        assertEquals("Fizz", result.get(98));
        assertEquals("Buzz", result.get(99));
    }
}