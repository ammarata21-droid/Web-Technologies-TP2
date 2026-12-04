import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
public class TestJDBC {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/isimm_lab2";
        String user = "root";
        String password = "root21301";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Connection successful!");
            Statement stmt = conn.createStatement();
            String sql = "SELECT * FROM students";
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("\n--- Student List ---");

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String section = rs.getString("section");
                double grade = rs.getDouble("grade");

                System.out.println(
                    id + " nom: " + name + " section: "
                    + section + " grade: " + grade
                );
            }

            rs.close();
            stmt.close();

         String sqlGL = "SELECT * FROM students WHERE section = ?";

         PreparedStatement pstmt = conn.prepareStatement(sqlGL);

         pstmt.setString(1, "GL");

         ResultSet rsGL = pstmt.executeQuery();

         System.out.println("\n--- Students in GL Section ---");

         while (rsGL.next()) {

             int id = rsGL.getInt("id");
             String name = rsGL.getString("name");
             String section = rsGL.getString("section");
             double grade = rsGL.getDouble("grade");

             System.out.println(
                 id + " | " + name + " | "
                 + section + " | " + grade
             );
         }

         rsGL.close();
         pstmt.close();
         String insertSQL =
        		    "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";

        		PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
        		insertStmt.setString(1, "Ahmed");
        		insertStmt.setString(2, "GL");
        		insertStmt.setDouble(3, 16.0);
        		int rowsInserted = insertStmt.executeUpdate();

        		System.out.println("Inserted rows: " + rowsInserted);

        		insertStmt.close();
        		String updateSQL =
        			    "UPDATE students SET grade = ? WHERE name = ?";

        			PreparedStatement updateStmt = conn.prepareStatement(updateSQL);

        			updateStmt.setDouble(1, 18.0);
        			updateStmt.setString(2, "Ahmed");

        			int rowsUpdated = updateStmt.executeUpdate();

        			System.out.println("Updated rows: " + rowsUpdated);

        			updateStmt.close();
        			String deleteSQL =
        				    "DELETE FROM students WHERE name = ?";

        				PreparedStatement deleteStmt = conn.prepareStatement(deleteSQL);

        				deleteStmt.setString(1, "Ahmed");

        				int rowsDeleted = deleteStmt.executeUpdate();

        				System.out.println("Deleted rows: " + rowsDeleted);

        				deleteStmt.close();
        				Statement finalStmt = conn.createStatement();

        				ResultSet finalRS = finalStmt.executeQuery(
        				    "SELECT * FROM students"
        				);

        				System.out.println("\n--- Final Student List ---");

        				while (finalRS.next()) {
        				    System.out.println(
        				        finalRS.getInt("id") + " | " +
        				        finalRS.getString("name") + " | " +
        				        finalRS.getString("section") + " | " +
        				        finalRS.getDouble("grade")
        				    );
        				}

        				finalRS.close();
        				finalStmt.close();
            conn.close();

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
    
}
