package skillbridge.controller;

import skillbridge.model.Opportunity;
import skillbridge.model.UserSession;
import skillbridge.service.AnalysisService;
import skillbridge.service.SkillService;

import java.util.List;

/**
 * Provides summary data for the dashboard.
 */
public class DashboardController {
    
    private final SkillService skillService;
    private final AnalysisService analysisService;

    public DashboardController() {
        this.skillService = new SkillService();
        this.analysisService = new AnalysisService();
    }
    
    /**
     * Returns the total number of skills the current user has.
     */
    public int getTotalUserSkills() {
        if (!UserSession.getInstance().isLoggedIn()) return 0;
        int userId = UserSession.getInstance().getCurrentUser().getId();
        return skillService.getUserSkills(userId).size();
    }
    
    /**
     * Returns total number of available opportunities.
     */
    public int getTotalOpportunities() {
        return analysisService.getAllOpportunities().size();
    }
    
    /**
     * Retrieves all opportunities for display.
     */
    public List<Opportunity> fetchAllOpportunities() {
        return analysisService.getAllOpportunities();
    }
}
