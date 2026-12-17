
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

    // Student Registration
    public boolean registerStudent(Student student) {

        String sql = "INSERT INTO students "
                + "(name, email, password) VALUES (?, ?, ?)";

        try {
            String hashedPassword =
                    PasswordUtil.hashPassword(
                            student.getPassword()
                    );

            Connection con = DBConnection.getConnection();

            if (con == null) {
                return false;
            }

            try (con;
                 PreparedStatement ps =
                         con.prepareStatement(sql)) {

                ps.setString(1, student.getName());
                ps.setString(2, student.getEmail());
                ps.setString(3, hashedPassword);

                int result = ps.executeUpdate();

                return result > 0;
            }

        } catch (Exception e) {
            System.out.println("Registration failed!");
            e.printStackTrace();
            return false;
        }
    }

    // Student Login
    public Student loginStudent(String email, String password) {

        String sql = "SELECT * FROM students WHERE email = ?";

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                return null;
            }

            try (con;
                 PreparedStatement ps =
                         con.prepareStatement(sql)) {

                ps.setString(1, email);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String storedPassword =
                                rs.getString("password");

                        if (PasswordUtil.verifyPassword(
                                password, storedPassword)) {

                            return new Student(
                                    rs.getInt("student_id"),
                                    rs.getString("name"),
                                    rs.getString("email"),
                                    null
                            );
                        }
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Login failed!");
            e.printStackTrace();
        }

        return null;
    }
}
