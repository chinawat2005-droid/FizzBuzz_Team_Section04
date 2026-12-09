public class BuzzRule {
    public String apply(int n) {
        return n % 5 == 0 ? "Buzz" : String.valueOf(n);
    }
}