import java.util.function.Predicate;

public class Orlova {
    public static void main(String[] args) {
        int n = 21;
        Predicate<Integer> isThree = value -> value % 3 == 0;
        if (isThree.test(n))
            System.out.println(n + " делится на 3");
        else
            System.out.println(n + " не делится на 3");
    }
}
