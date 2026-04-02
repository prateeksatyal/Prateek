package skillbridge.view;

import skillbridge.controller.DashboardController;
import skillbridge.model.UserSession;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {
    private final MainFrame mainFrame;
    private final DashboardController dashboardController;
    
    private JLabel welcomeLabel;
    private JLabel totalSkillsLabel;
    private JLabel totalOpsLabel;

    public DashboardPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.dashboardController = new DashboardController();
        setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        // Top Nav bar
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        navPanel.setBackground(new Color(60, 63, 65));
        
        JButton btnSkills = new JButton("Manage Skills");
        JButton btnOps = new JButton("View Opportunities");
        JButton btnLogout = new JButton("Logout");
        
        btnSkills.addActionListener(e -> mainFrame.showPanel("SKILLS"));
        btnOps.addActionListener(e -> mainFrame.showPanel("OPPORTUNITIES"));
        btnLogout.addActionListener(e -> {
            UserSession.getInstance().logout();
            mainFrame.showPanel("LOGIN");
        });
        
        navPanel.add(btnSkills);
        navPanel.add(btnOps);
        navPanel.add(btnLogout);
        add(navPanel, BorderLayout.NORTH);

        // Center Content
        JPanel contentPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0; gbc.gridy = 0;
        
        welcomeLabel = new JLabel("Welcome!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        contentPanel.add(welcomeLabel, gbc);
        
        gbc.gridy++;
        totalSkillsLabel = new JLabel("My Total Skills: 0");
        totalSkillsLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        contentPanel.add(totalSkillsLabel, gbc);
        
        gbc.gridy++;
        totalOpsLabel = new JLabel("Available Opportunities: 0");
        totalOpsLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        contentPanel.add(totalOpsLabel, gbc);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    public void refreshData() {
        if (UserSession.getInstance().isLoggedIn()) {
            welcomeLabel.setText("Welcome, " + UserSession.getInstance().getCurrentUser().getName() + "!");
        }
        totalSkillsLabel.setText("My Total Skills: " + dashboardController.getTotalUserSkills());
        totalOpsLabel.setText("Available Opportunities: " + dashboardController.getTotalOpportunities());
    }
}
