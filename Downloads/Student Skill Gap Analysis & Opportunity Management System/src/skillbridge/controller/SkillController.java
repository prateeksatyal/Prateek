package skillbridge.controller;

import skillbridge.model.UserSession;
import skillbridge.model.UserSkill;
import skillbridge.service.SkillService;

import java.util.List;

/**
 * Controller handling user skills management from the UI.
 */
public class SkillController {
    
    private final SkillService skillService;

    public SkillController() {
        this.skillService = new SkillService();
    }

    public List<UserSkill> getCurrentUserSkills() throws Exception {
        if (!UserSession.getInstance().isLoggedIn()) {
            throw new Exception("No user is currently logged in.");
        }
        int userId = UserSession.getInstance().getCurrentUser().getId();
        return skillService.getUserSkills(userId);
    }
    
    public void addSkill(String skillName, String proficiency) throws Exception {
        if (!UserSession.getInstance().isLoggedIn()) {
            throw new Exception("No user is currently logged in.");
        }
        int userId = UserSession.getInstance().getCurrentUser().getId();
        skillService.addSkillToUser(userId, skillName, proficiency);
    }
    
    public void removeSkill(int skillId) throws Exception {
        if (!UserSession.getInstance().isLoggedIn()) {
            throw new Exception("No user is currently logged in.");
        }
        int userId = UserSession.getInstance().getCurrentUser().getId();
        skillService.removeSkillFromUser(userId, skillId);
    }
}
