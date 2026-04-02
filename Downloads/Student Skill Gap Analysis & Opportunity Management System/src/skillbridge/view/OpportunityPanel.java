package skillbridge.view;

import skillbridge.controller.DashboardController;
import skillbridge.controller.SkillController;
import skillbridge.model.Opportunity;
import skillbridge.model.Skill;
import skillbridge.model.UserSession;
import skillbridge.model.UserSkill;
import skillbridge.service.AnalysisService;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public class OpportunityPanel extends JPanel {
    private final MainFrame mainFrame;
    private final DashboardController dashboardController;
    private final AnalysisService analysisService;
    private final SkillController skillController;

    private JList<Opportunity> oppList;
    private DefaultListModel<Opportunity> listModel;
    
    private JTextArea descriptionArea;
    private JTextArea requiredSkillsArea;
    private JTextArea missingSkillsArea;

    public OpportunityPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.dashboardController = new DashboardController();
        this.analysisService = new AnalysisService();
        this.skillController = new SkillController();
        setLayout(new BorderLayout());
        initUI();
    }

    private void initUI() {
        // Navigation bar
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backBtn = new JButton("Back to Dashboard");
        backBtn.addActionListener(e -> mainFrame.showPanel("DASHBOARD"));
        navPanel.add(backBtn);
        add(navPanel, BorderLayout.NORTH);

        // Left split: List of opportunities
        listModel = new DefaultListModel<>();
        oppList = new JList<>(listModel);
        oppList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Custom cell renderer to just show title
        oppList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Opportunity) {
                    setText(((Opportunity) value).getTitle());
                }
                return this;
            }
        });
        
        oppList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displayOpportunityDetails(oppList.getSelectedValue());
            }
        });
        
        JScrollPane listScrollPane = new JScrollPane(oppList);
        listScrollPane.setBorder(BorderFactory.createTitledBorder("Available Opportunities"));
        listScrollPane.setPreferredSize(new Dimension(250, 0));
        add(listScrollPane, BorderLayout.WEST);

        // Center split: Details and Analysis
        JPanel detailsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        descriptionArea = createTextArea("Description:");
        requiredSkillsArea = createTextArea("Required Skills for this Role:");
        
        missingSkillsArea = createTextArea("Skill Gap Analysis (Missing Skills):");
        missingSkillsArea.setForeground(Color.RED);
        missingSkillsArea.setFont(new Font("Arial", Font.BOLD, 14));
        
        detailsPanel.add(new JScrollPane(descriptionArea));
        detailsPanel.add(new JScrollPane(requiredSkillsArea));
        detailsPanel.add(new JScrollPane(missingSkillsArea));
        
        add(detailsPanel, BorderLayout.CENTER);
    }
    
    private JTextArea createTextArea(String title) {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        TitledBorder border = BorderFactory.createTitledBorder(title);
        area.setBorder(border);
        return area;
    }
    
    private void displayOpportunityDetails(Opportunity opp) {
        if (opp == null) {
            descriptionArea.setText("");
            requiredSkillsArea.setText("");
            missingSkillsArea.setText("");
            return;
        }

        descriptionArea.setText(opp.getDescription());
        
        StringBuilder reqSkills = new StringBuilder();
        for (Skill s : opp.getRequiredSkills()) {
            reqSkills.append("• ").append(s.getSkillName()).append("\n");
        }
        requiredSkillsArea.setText(reqSkills.length() > 0 ? reqSkills.toString() : "No specific skills required.");
        
        // Execute Skill Gap Analysis
        if (UserSession.getInstance().isLoggedIn()) {
            try {
                List<UserSkill> mySkills = skillController.getCurrentUserSkills();
                List<Skill> gap = analysisService.analyzeSkillGap(mySkills, opp);
                
                if (gap.isEmpty()) {
                    missingSkillsArea.setForeground(new Color(34, 139, 34)); // Forest Green
                    missingSkillsArea.setText("You have all the required skills!");
                } else {
                    missingSkillsArea.setForeground(Color.RED);
                    StringBuilder gapReport = new StringBuilder("You are missing the following skills:\n");
                    for (Skill s : gap) {
                        gapReport.append("❌ ").append(s.getSkillName()).append("\n");
                    }
                    missingSkillsArea.setText(gapReport.toString());
                }
                
            } catch (Exception e) {
                missingSkillsArea.setText("Error analyzing skills: " + e.getMessage());
            }
        }
    }

    public void refreshData() {
        listModel.clear();
        List<Opportunity> ops = dashboardController.fetchAllOpportunities();
        for (Opportunity o : ops) {
            listModel.addElement(o);
        }
        
        descriptionArea.setText("");
        requiredSkillsArea.setText("");
        missingSkillsArea.setText("Select an opportunity to run Gap Analysis.");
        missingSkillsArea.setForeground(Color.BLACK);
    }
}
