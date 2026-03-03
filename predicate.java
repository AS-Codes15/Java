import java.util.function.Predicate;

public class predicate {
    public static void main(String[] args) {
        Predicate<Integer> predicate= x-> x>10000;
        System.out.println(predicate.test(200000));
        
    }
}
