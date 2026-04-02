package skillbridge.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model class representing an Opportunity (Job/Internship/Project).
 */
public class Opportunity {
    private int id;
    private String title;
    private String description;
    
    // We can store a list of required skills inside the model for convenience in the UI
    private List<Skill> requiredSkills;

    public Opportunity() {
        this.requiredSkills = new ArrayList<>();
    }

    public Opportunity(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredSkills = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Skill> getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(List<Skill> requiredSkills) { this.requiredSkills = requiredSkills; }
    
    public void addRequiredSkill(Skill skill) {
        this.requiredSkills.add(skill);
    }
}
