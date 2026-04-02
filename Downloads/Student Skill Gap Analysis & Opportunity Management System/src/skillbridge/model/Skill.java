package skillbridge.model;

import java.util.Objects;

/**
 * Model class representing a Skill.
 */
public class Skill {
    private int id;
    private String skillName;

    public Skill() {}

    public Skill(int id, String skillName) {
        this.id = id;
        this.skillName = skillName;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Skill skill = (Skill) o;
        return Objects.equals(skillName, skill.skillName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillName);
    }
    
    @Override
    public String toString() {
        return skillName;
    }
}
