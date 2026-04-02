package skillbridge.view;

import skillbridge.controller.AuthController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class RegisterPanel extends JPanel {
    private final MainFrame mainFrame;
    private final AuthController authController;
    
    private JTextField nameField;
    private JTextField emailField;
    private JPasswordField passwordField;

    public RegisterPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.authController = new AuthController();
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("Register Student");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        nameField = new JTextField(20);
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        
        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back to Login");
        
        registerBtn.addActionListener(this::handleRegister);
        backBtn.addActionListener(e -> mainFrame.showPanel("LOGIN"));
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);
        
        gbc.gridwidth = 1; gbc.gridy++;
        add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1;
        add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        add(passwordField, gbc);
        
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JPanel btnPanel = new JPanel();
        btnPanel.add(registerBtn);
        btnPanel.add(backBtn);
        add(btnPanel, gbc);
    }

    private void handleRegister(ActionEvent e) {
        String name = nameField.getText();
        String email = emailField.getText();
        String pass = new String(passwordField.getPassword());
        
        try {
            authController.register(name, email, pass);
            JOptionPane.showMessageDialog(this, "Registration Successful! You can now login.");
            nameField.setText("");
            emailField.setText("");
            passwordField.setText("");
            mainFrame.showPanel("LOGIN");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
