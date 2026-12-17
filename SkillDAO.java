
package careerguidance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SkillDAO {

    // Get all available skills
    public ArrayList<Skill> getAllSkills() {

        ArrayList<Skill> skills = new ArrayList<>();

        String sql = "SELECT * FROM skills";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int skillId = rs.getInt("skill_id");
                String skillName = rs.getString("skill_name");

                Skill skill = new Skill(skillId, skillName);

                skills.add(skill);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving skills!");
            e.printStackTrace();
        }

        return skills;
    }
}
