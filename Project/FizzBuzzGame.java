import java.util.ArrayList;
import java.util.List;

public class FizzBuzzGame {
    private final FizzRule fizz = new FizzRule();
    private final BuzzRule buzz = new BuzzRule();

    public List<String> run(int max) {
        List<String> out = new ArrayList<>();
        for (int i = 1; i <= max; i++) {
            out.add(convert(i));
        }
        return out;
    }

    private String convert(int n) {
        String number = String.valueOf(n);

        // ต้องเช็ก FizzBuzz ก่อน ไม่งั้นเลข 15 จะกลายเป็น Fizz
        String r = FizzBuzzRule.apply(n);
        if (!r.isEmpty() && !r.equals(number)) return r;

        r = fizz.apply(n);
        if (!r.equals(number)) return r;

        return buzz.apply(n);
    }
}