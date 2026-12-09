public class FizzRule {
    public String apply(int n) {
        return n % 3 == 0 ? "Fizz" : String.valueOf(n);
    }
}