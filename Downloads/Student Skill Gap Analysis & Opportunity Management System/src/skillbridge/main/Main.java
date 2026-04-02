package skillbridge.main;

import skillbridge.dao.OpportunityDAO;
import skillbridge.dao.SkillDAO;
import skillbridge.model.Opportunity;
import skillbridge.util.DatabaseInitializer;
import skillbridge.view.MainFrame;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize SQLite Database Tables
        DatabaseInitializer.initializeDatabase();
        
        // 2. Seed initial data if the database is new (for demo purposes)
        seedSampleData();

        // 3. Launch GUI safely using SwingUtilities
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to set System look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace(); // Fallback to default Metal theme if failed
            }
            
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
    
    /**
     * Seeds dummy opportunity data so the student has something to analyze 
     * out of the box when they compile and run.
     */
    private static void seedSampleData() {
        OpportunityDAO oppDAO = new OpportunityDAO();
        List<Opportunity> existing = oppDAO.getAllOpportunities();
        
        if (existing.isEmpty()) {
            System.out.println("Seeding initial Opportunities and Skills to database...");
            SkillDAO skillDAO = new SkillDAO();
            
            // Opportunity 1
            Opportunity opp1 = new Opportunity(0, "Junior Java Developer", "A great starting role for fresh graduates. Focuses on backend systems.");
            int id1 = oppDAO.insertOpportunity(opp1);
            int javaId = skillDAO.getOrInsertSkill("Java");
            int sqlId = skillDAO.getOrInsertSkill("SQL");
            int oopId = skillDAO.getOrInsertSkill("OOP");
            oppDAO.addSkillToOpportunity(id1, javaId);
            oppDAO.addSkillToOpportunity(id1, sqlId);
            oppDAO.addSkillToOpportunity(id1, oopId);
            
            // Opportunity 2
            Opportunity opp2 = new Opportunity(0, "Web Security Intern", "Audit the security of our internal web portals. Requires networking knowledge.");
            int id2 = oppDAO.insertOpportunity(opp2);
            int cyberId = skillDAO.getOrInsertSkill("Cybersecurity");
            int linuxId = skillDAO.getOrInsertSkill("Linux");
            int networkingId = skillDAO.getOrInsertSkill("Networking");
            oppDAO.addSkillToOpportunity(id2, cyberId);
            oppDAO.addSkillToOpportunity(id2, linuxId);
            oppDAO.addSkillToOpportunity(id2, networkingId);
            
            System.out.println("Seeding completed.");
        }
    }
}
