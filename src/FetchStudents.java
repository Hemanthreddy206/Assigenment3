import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchStudents {
    public static void main(String[] args) {
        // JDBC URL, username, and password of MySQL server
        String url = "jdbc:mysql://localhost:3306/schooldb"; // change database name if needed
        String user = "root"; // your MySQL username
        String password = "your_password"; // your MySQL password

        // SQL query
        String query = "SELECT * FROM students";

        try {
            // 1️⃣ Load MySQL JDBC driver (optional for modern Java)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish the connection
            Connection con = DriverManager.getConnection(url, user, password);

            // 3️⃣ Create a statement
            Statement stmt = con.createStatement();

            // 4️⃣ Execute query
            ResultSet rs = stmt.executeQuery(query);

            // 5️⃣ Process the result set
            System.out.println("ID\tName\t\tAge\tCourse");
            System.out.println("---------------------------------------");

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String course = rs.getString("course");

                System.out.println(id + "\t" + name + "\t\t" + age + "\t" + course);
            }

            // 6️⃣ Close connections
            rs.close();
            stmt.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
