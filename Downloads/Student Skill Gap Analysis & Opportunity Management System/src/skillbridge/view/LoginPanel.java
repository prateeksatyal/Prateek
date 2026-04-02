package skillbridge.view;

import skillbridge.controller.AuthController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginPanel extends JPanel {
    private final MainFrame mainFrame;
    private final AuthController authController;
    
    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        this.authController = new AuthController();
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("SkillBridge Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Go to Register");
        
        loginBtn.addActionListener(this::handleLogin);
        registerBtn.addActionListener(e -> mainFrame.showPanel("REGISTER"));
        
        // Layout components
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);
        
        gbc.gridwidth = 1; gbc.gridy++;
        add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Password:"), gbc);
        gbc.gridx = 1;
        add(passwordField, gbc);
        
        gbc.gridx = 0; gbc.gridy++; gbc.gridwidth = 2;
        JPanel btnPanel = new JPanel();
        btnPanel.add(loginBtn);
        btnPanel.add(registerBtn);
        add(btnPanel, gbc);
    }

    private void handleLogin(ActionEvent e) {
        String email = emailField.getText();
        String pass = new String(passwordField.getPassword());
        
        try {
            authController.login(email, pass);
            JOptionPane.showMessageDialog(this, "Login Successful!");
            emailField.setText("");
            passwordField.setText("");
            mainFrame.onLoginSuccess();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
