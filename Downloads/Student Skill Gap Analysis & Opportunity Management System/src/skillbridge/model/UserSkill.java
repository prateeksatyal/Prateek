package skillbridge.model;

/**
 * Represents the association between a User and a Skill (Junction table model).
 */
public class UserSkill {
    private int userId;
    private int skillId;
    private String skillName;
    private String proficiencyLevel;

    public UserSkill() {}

    public UserSkill(int userId, int skillId, String skillName, String proficiencyLevel) {
        this.userId = userId;
        this.skillId = skillId;
        this.skillName = skillName;
        this.proficiencyLevel = proficiencyLevel;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getSkillId() { return skillId; }
    public void setSkillId(int skillId) { this.skillId = skillId; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getProficiencyLevel() { return proficiencyLevel; }
    public void setProficiencyLevel(String proficiencyLevel) { this.proficiencyLevel = proficiencyLevel; }
}
