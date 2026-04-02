package skillbridge.view;

import skillbridge.controller.SkillController;
import skillbridge.model.UserSkill;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SkillPanel extends JPanel {
    private final MainFrame mainFrame;
    private final SkillController skillController;
    
    private DefaultTableModel tableModel;
    private JTable skillTable;
    
    private JTextField skillNameField;
    private JComboBox<String> proficiencyBox;

    public SkillPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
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

        // Center: JTable
        String[] columns = {"Skill ID", "Skill Name", "Proficiency Level"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read only
            }
        };
        skillTable = new JTable(tableModel);
        add(new JScrollPane(skillTable), BorderLayout.CENTER);

        // Bottom: Add Skill Form
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Skill"));
        
        skillNameField = new JTextField(15);
        proficiencyBox = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Expert"});
        JButton addSkillBtn = new JButton("Add Skill");
        JButton removeSkillBtn = new JButton("Remove Selected Skill");
        
        addSkillBtn.addActionListener(e -> addSkill());
        removeSkillBtn.addActionListener(e -> removeSelectedSkill());
        
        formPanel.add(new JLabel("Skill Name:"));
        formPanel.add(skillNameField);
        formPanel.add(new JLabel("Proficiency:"));
        formPanel.add(proficiencyBox);
        formPanel.add(addSkillBtn);
        formPanel.add(removeSkillBtn);
        
        add(formPanel, BorderLayout.SOUTH);
    }
    
    private void addSkill() {
        String name = skillNameField.getText();
        String proficiency = (String) proficiencyBox.getSelectedItem();
        try {
            skillController.addSkill(name, proficiency);
            skillNameField.setText("");
            refreshData();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void removeSelectedSkill() {
        int selectedRow = skillTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a skill to remove.");
            return;
        }
        
        int skillId = (int) tableModel.getValueAt(selectedRow, 0);
        try {
            skillController.removeSkill(skillId);
            refreshData();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        try {
            List<UserSkill> skills = skillController.getCurrentUserSkills();
            for (UserSkill us : skills) {
                tableModel.addRow(new Object[]{us.getSkillId(), us.getSkillName(), us.getProficiencyLevel()});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
