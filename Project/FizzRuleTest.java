import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzRuleTest {
    private final FizzRule rule = new FizzRule();

    @Test
    void multipleOfThreeReturnsFizz() {
        assertEquals("Fizz", rule.apply(3));
        assertEquals("Fizz", rule.apply(9));
    }

    @Test
    void nonMultipleOfThreeReturnsNumber() {
        assertEquals("1", rule.apply(1));
        assertEquals("5", rule.apply(5));
    }
}