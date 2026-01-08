import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void addStudent(Student student) {
    if (student.getName() == null || student.getName().trim().isEmpty()
            || student.getEmail() == null || student.getEmail().trim().isEmpty()) {
        System.out.println("Invalid input: Name and Email are required");
        return;
    }

    String query = "INSERT INTO students(name, email, course) VALUES(?,?,?)";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(query)) {

        ps.setString(1, student.getName());
        ps.setString(2, student.getEmail());
        ps.setString(3, student.getCourse());
        ps.executeUpdate();

        System.out.println("Student added successfully");

    } catch (Exception e) {
        System.out.println("Error adding student");
    }
}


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
                        rs.getString("course")
                ));
            }

        } catch (Exception e) {
            System.out.println("Error fetching students");
        }
        return list;
    }

    public void updateStudent(int id, String course) {
        String query = "UPDATE students SET course=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, course);
            ps.setInt(2, id);
            ps.executeUpdate();
            System.out.println("Student updated");

        } catch (Exception e) {
            System.out.println("Update failed");
        }
    }

    public void deleteStudent(int id) {
        String query = "DELETE FROM students WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Student deleted");

        } catch (Exception e) {
            System.out.println("Delete failed");
        }
    }
}
