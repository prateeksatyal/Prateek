package skillbridge.view;

import javax.swing.*;
import java.awt.*;

/**
 * The main application window holding all panels within a CardLayout.
 */
public class MainFrame extends JFrame {
    
    private final CardLayout cardLayout;
    private final JPanel mainPanel;

    // View Panels
    private LoginPanel loginPanel;
    private RegisterPanel registerPanel;
    private DashboardPanel dashboardPanel;
    private SkillPanel skillPanel;
    private OpportunityPanel opportunityPanel;

    public MainFrame() {
        setTitle("SkillBridge - Opportunity Management");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Initialize Panels
        loginPanel = new LoginPanel(this);
        registerPanel = new RegisterPanel(this);
        
        // Will initialize authenticated panels upon login to fetch fresh data
        
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(registerPanel, "REGISTER");
        
        add(mainPanel);
    }
    
    /**
     * Called when a user successfully logs in. Initializes data-heavy panels.
     */
    public void onLoginSuccess() {
        dashboardPanel = new DashboardPanel(this);
        skillPanel = new SkillPanel(this);
        opportunityPanel = new OpportunityPanel(this);
        
        mainPanel.add(dashboardPanel, "DASHBOARD");
        mainPanel.add(skillPanel, "SKILLS");
        mainPanel.add(opportunityPanel, "OPPORTUNITIES");
        
        showPanel("DASHBOARD");
    }
    
    /**
     * Switches the currently visible panel.
     */
    public void showPanel(String panelName) {
        // Simple refresh logic before showing
        if (panelName.equals("DASHBOARD") && dashboardPanel != null) {
            dashboardPanel.refreshData();
        } else if (panelName.equals("SKILLS") && skillPanel != null) {
            skillPanel.refreshData();
        } else if (panelName.equals("OPPORTUNITIES") && opportunityPanel != null) {
            opportunityPanel.refreshData();
        }
        
        cardLayout.show(mainPanel, panelName);
    }
}
