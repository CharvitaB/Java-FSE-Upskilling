import java.lang.reflect.Method;

public class Exercise39 {

    public void greet() {

        System.out.println(
                "Hello from Reflection"
        );
    }

    public static void main(String[] args)
            throws Exception {

        Class<?> cls =
                Class.forName("Exercise39");

        Object obj =
                cls.getDeclaredConstructor()
                   .newInstance();

        Method method =
                cls.getDeclaredMethod("greet");

        method.invoke(obj);
    }
}