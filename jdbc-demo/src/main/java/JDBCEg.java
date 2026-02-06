import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCEg {
    private static String URL = "jdbc:mysql://localhost:3306/<nameofdatabase>";
    private static String USER = "root";
    private static String PASSWORD = "<password>";

    public static void main(String[] args) throws SQLException {
        // try with resources
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)){
            System.out.println("connected to database");
            insertStudent(connection, "Alice", "alice@example");
        } catch (SQLException e) {
            e.printStackTrace();
        }

//        Connection connection = null;
//        try {
//            connection = DriverManager.getConnection(URL, USER, PASSWORD);
//            System.out.println("connected to database");
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } finally {
//            connection.close();
//        }
    }

    private static void insertStudent(Connection connection, String name, String email){
        String sql = "INSERT INTO STUDENT (namse, email) VALUES ('" + name + "','" + email + "')";
        try(Statement stmt = connection.createStatement()){
            int rows = stmt.executeUpdate(sql);
            System.out.println("Inserted : " + rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
