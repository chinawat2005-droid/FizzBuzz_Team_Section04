import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BuzzRuleTest {
    private final BuzzRule rule = new BuzzRule();

    @Test
    void multipleOfFiveReturnsBuzz() {
        assertEquals("Buzz", rule.apply(5));
        assertEquals("Buzz", rule.apply(10));
    }

    @Test
    void nonMultipleOfFiveReturnsNumber() {
        assertEquals("1", rule.apply(1));
        assertEquals("4", rule.apply(4));
    }
}