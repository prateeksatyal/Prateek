package skillbridge.dao;

import skillbridge.model.Opportunity;
import skillbridge.model.Skill;
import skillbridge.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OpportunityDAO {

    /**
     * Fetches all registered opportunities.
     */
    public List<Opportunity> getAllOpportunities() {
        List<Opportunity> opportunities = new ArrayList<>();
        String query = "SELECT * FROM opportunities";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
             
            while (rs.next()) {
                Opportunity opp = new Opportunity(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("description")
                );
                // Also fetch required skills for this opportunity
                opp.setRequiredSkills(getOpportunitySkills(opp.getId()));
                opportunities.add(opp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return opportunities;
    }

    /**
     * Fetches required skills for an opportunity.
     */
    public List<Skill> getOpportunitySkills(int opportunityId) {
        List<Skill> requiredSkills = new ArrayList<>();
        String query = "SELECT s.id, s.skill_name " +
                       "FROM opportunity_skills os " +
                       "JOIN skills s ON os.skill_id = s.id " +
                       "WHERE os.opportunity_id = ?";
                       
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, opportunityId);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                requiredSkills.add(new Skill(
                    rs.getInt("id"),
                    rs.getString("skill_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requiredSkills;
    }
    
    /**
     * Helper to insert a new opportunity (mainly for seeding or Admin UI).
     * @return inserted ID or -1.
     */
    public int insertOpportunity(Opportunity opp) {
        String query = "INSERT INTO opportunities (title, description) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
             
            pstmt.setString(1, opp.getTitle());
            pstmt.setString(2, opp.getDescription());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    /**
     * Adds a required skill to an opportunity.
     */
    public boolean addSkillToOpportunity(int opportunityId, int skillId) {
        String query = "INSERT OR IGNORE INTO opportunity_skills (opportunity_id, skill_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
             
            pstmt.setInt(1, opportunityId);
            pstmt.setInt(2, skillId);
            
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
