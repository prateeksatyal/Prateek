package skillbridge.service;

import skillbridge.model.Opportunity;
import skillbridge.model.Skill;
import skillbridge.model.UserSkill;
import skillbridge.dao.OpportunityDAO;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AnalysisService {
    
    private final OpportunityDAO opportunityDAO;

    public AnalysisService() {
        this.opportunityDAO = new OpportunityDAO();
    }

    /**
     * Calculates the skill gap between a user's skills and an opportunity's required skills.
     * Uses Set theory (Required \ User) to find missing skills efficiently.
     * 
     * @param userSkills List of skills the user currently holds.
     * @param opportunity The opportunity to evaluate against.
     * @return List of Skills that the user is missing for the given opportunity.
     */
    public List<Skill> analyzeSkillGap(List<UserSkill> userSkills, Opportunity opportunity) {
        
        // Extract just the skill names from the user's skills (convert to lower case for case-insensitive match)
        Set<String> userSkillNames = userSkills.stream()
                .map(us -> us.getSkillName().toLowerCase().trim())
                .collect(Collectors.toSet());

        List<Skill> missingSkills = new ArrayList<>();

        for (Skill required : opportunity.getRequiredSkills()) {
            if (!userSkillNames.contains(required.getSkillName().toLowerCase().trim())) {
                missingSkills.add(required);
            }
        }

        return missingSkills;
    }
    
    /**
     * Provide access to OpportunityDAO to fetch opportunities
     */
    public List<Opportunity> getAllOpportunities() {
        return opportunityDAO.getAllOpportunities();
    }
}
