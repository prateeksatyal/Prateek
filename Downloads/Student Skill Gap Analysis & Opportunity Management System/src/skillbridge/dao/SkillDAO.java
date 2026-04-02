package skillbridge.dao;

import skillbridge.model.Skill;
import skillbridge.model.UserSkill;
import skillbridge.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SkillDAO {

    /**
     * Fetches all registered system skills.
     */
    public List<Skill> getAllSkills() {
        List<Skill> skills = new ArrayList<>();
        String query = "SELECT * FROM skills ORDER BY skill_name";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
             
            while (rs.next()) {
                skills.add(new Skill(rs.getInt("id"), rs.getString("skill_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return skills;
    }

    /**
     * Fetches a specific user's skills.
     */
    public List<UserSkill> getUserSkills(int userId) {
        List<UserSkill> userSkills = new ArrayList<>();
        String query = "SELECT us.user_id, us.skill_id, s.skill_name, us.proficiency_level " +
                       "FROM user_skills us " +
                       "JOIN skills s ON us.skill_id = s.id " +
                       "WHERE us.user_id = ?";
                       
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                userSkills.add(new UserSkill(
                    rs.getInt("user_id"),
                    rs.getInt("skill_id"),
                    rs.getString("skill_name"),
                    rs.getString("proficiency_level")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userSkills;
    }

    /**
     * Gets or creates a new master skill and returns its ID.
     */
    public int getOrInsertSkill(String skillName) {
        String selectQuery = "SELECT id FROM skills WHERE skill_name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement selectStmt = conn.prepareStatement(selectQuery)) {
            
            selectStmt.setString(1, skillName);
            ResultSet rs = selectStmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
            
            // If not found, insert
            String insertQuery = "INSERT INTO skills (skill_name) VALUES (?)";
            try (PreparedStatement insertStmt = conn.prepareStatement(insertQuery, Statement.RETURN_GENERATED_KEYS)) {
                insertStmt.setString(1, skillName);
                insertStmt.executeUpdate();
                ResultSet generatedKeys = insertStmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return generatedKeys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    /**
     * Assigns a skill to a user.
     */
    public boolean addUserSkill(int userId, int skillId, String proficiencyLevel) {
        // Use Insert Or Replace for SQLite to avoid duplicates simply
        String query = "INSERT OR REPLACE INTO user_skills (user_id, skill_id, proficiency_level) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, userId);
            pstmt.setInt(2, skillId);
            pstmt.setString(3, proficiencyLevel);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Removes a skill from a user.
     */
    public boolean removeUserSkill(int userId, int skillId) {
        String query = "DELETE FROM user_skills WHERE user_id = ? AND skill_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, userId);
            pstmt.setInt(2, skillId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
