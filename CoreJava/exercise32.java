import java.sql.*;

public class Exercise32 {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "password"
            );

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students VALUES (?,?)"
            );

            ps.setInt(1, 101);
            ps.setString(2, "Rahul");

            ps.executeUpdate();

            System.out.println("Record Inserted");

            con.close();

        } catch(Exception e) {

            System.out.println(e);
        }
    }
}