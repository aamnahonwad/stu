import java.sql.*;

public class StudDAO {

    // CREATE
    public void addStudent(Student s) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "INSERT INTO stud_details(name,email,age) VALUES(?,?,?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, s.name);
            ps.setString(2, s.email);
            ps.setInt(3, s.age);

            ps.executeUpdate();

            System.out.println("Student Added Successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ
    public void viewStudents() {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM stud_details";

            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("email") + " | " +
                        rs.getInt("age")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateStudent(int id, String name, int age) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "UPDATE stud_details SET name=?, age=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            ps.executeUpdate();

            System.out.println("Student Updated");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(int id) {

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM stud_details WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Student Deleted");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}