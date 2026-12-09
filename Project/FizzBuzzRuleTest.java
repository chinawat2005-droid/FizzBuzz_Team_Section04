import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzRuleTest {
    @Test
    public void testDivisibleByThreeAndFive() {
        assertEquals("FizzBuzz", FizzBuzzRule.apply(15));
        assertEquals("FizzBuzz", FizzBuzzRule.apply(30));
        assertEquals("FizzBuzz", FizzBuzzRule.apply(45));
        assertEquals("FizzBuzz", FizzBuzzRule.apply(90));
    }

    @Test
    public void testNotDivisibleByThreeAndFive() {
        assertEquals("", FizzBuzzRule.apply(3));
        assertEquals("", FizzBuzzRule.apply(5));
        assertEquals("", FizzBuzzRule.apply(7));
    }

    @Test
    public void testBoundaryValues() {
        assertEquals("", FizzBuzzRule.apply(1));
        assertEquals("", FizzBuzzRule.apply(100));
    }
}
