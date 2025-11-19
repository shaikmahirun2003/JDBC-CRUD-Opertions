package operations;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    // 🔹 CREATE DATABASE AND TABLE
    public void createDatabaseAndTable() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 1: Connect to MySQL server (no DB)
            try (Connection con = DriverManager.getConnection(DBConnection.URL_ROOT, DBConnection.USER, DBConnection.PASSWORD);
                 Statement stmt = con.createStatement()) {

                // Step 2: Create database if not exists
                String createDB = "CREATE DATABASE IF NOT EXISTS jdbc_crud";
                stmt.executeUpdate(createDB);
                System.out.println("✅ Database 'jdbc_crud' checked/created successfully.");
            }

            // Step 3: Connect to the database and create table
            try (Connection con = DriverManager.getConnection(DBConnection.URL_WITH_DB, DBConnection.USER, DBConnection.PASSWORD);
                 Statement stmt = con.createStatement()) {

                String createTable = "CREATE TABLE IF NOT EXISTS students (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "name VARCHAR(100), " +
                        "email VARCHAR(100), " +
                        "age INT)";
                stmt.executeUpdate(createTable);
                System.out.println("✅ Table 'students' checked/created successfully.");
            }

        } catch (ClassNotFoundException e) {
            System.out.println(" JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(" SQL Error during database/table creation!");
            e.printStackTrace();
        }
    }

    // 🔹 INSERT
    public void insertStudent(Student s) {
        String query = "INSERT INTO students(name, email, age) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.executeUpdate();
            System.out.println("✅ Record inserted successfully!");
        } catch (SQLException e) {
            System.out.println("❌ SQL Error while inserting data!");
            e.printStackTrace();
        }
    }

    // 🔹 READ
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String query = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ SQL Error while fetching data!");
            e.printStackTrace();
        }
        return list;
    }

    // 🔹 UPDATE
    public void updateStudent(Student s) {
        String query = "UPDATE students SET name=?, email=?, age=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getId());
            ps.executeUpdate();
            System.out.println("✅ Record updated successfully!");
        } catch (SQLException e) {
            System.out.println("❌ SQL Error while updating data!");
            e.printStackTrace();
        }
    }

    // 🔹 DELETE
    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Record deleted successfully!");
        } catch (SQLException e) {
            System.out.println("❌ SQL Error while deleting data!");
            e.printStackTrace();
        }
    }
}
