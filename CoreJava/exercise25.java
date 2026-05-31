import java.util.HashMap;
import java.util.Scanner;

public class Exercise25 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Alice");
        students.put(102, "Bob");
        students.put(103, "Charlie");

        System.out.print("Enter Student ID: ");

        int id = sc.nextInt();

        System.out.println("Name: " + students.get(id));

        sc.close();
    }
}