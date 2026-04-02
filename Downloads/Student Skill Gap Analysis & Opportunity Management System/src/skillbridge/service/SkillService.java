package skillbridge.service;

import skillbridge.dao.SkillDAO;
import skillbridge.model.UserSkill;

import java.util.List;

public class SkillService {
    private final SkillDAO skillDAO;

    public SkillService() {
        this.skillDAO = new SkillDAO();
    }

    /**
     * Retrieves all skills associated with a specific user.
     */
    public List<UserSkill> getUserSkills(int userId) {
        return skillDAO.getUserSkills(userId);
    }

    /**
     * Adds a generic string-form skill to a user by verifying with master list.
     */
    public void addSkillToUser(int userId, String skillName, String proficiency) throws Exception {
        if (skillName == null || skillName.trim().isEmpty()) {
            throw new IllegalArgumentException("Skill name cannot be empty.");
        }
        
        // Ensure skill exists in master table or insert it
        int skillId = skillDAO.getOrInsertSkill(skillName.trim());
        if (skillId == -1) {
            throw new Exception("Failed to process skill in the database.");
        }
        
        boolean success = skillDAO.addUserSkill(userId, skillId, proficiency);
        if (!success) {
            throw new Exception("Failed to associate skill with user.");
        }
    }

    /**
     * Removes a skill from a user profile.
     */
    public void removeSkillFromUser(int userId, int skillId) throws Exception {
        boolean success = skillDAO.removeUserSkill(userId, skillId);
        if (!success) {
            throw new Exception("Failed to remove skill.");
        }
    }
}
