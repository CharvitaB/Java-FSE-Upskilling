import java.util.*;

public class Exercise27 {

    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Ravi",
                "Anu",
                "Kumar",
                "Bala"
        );

        Collections.sort(names,
                (a, b) -> a.compareTo(b));

        System.out.println(names);
    }
}