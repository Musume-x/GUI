/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import database.UserDAO;

/**
 *
 * @author miwa
 */
public class RegisterForm extends javax.swing.JFrame {

    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JButton registerButton;
    private JButton cancelButton;
    private JLabel titleLabel;
    private JLabel usernameLabel;
    private JLabel emailLabel;
    private JLabel passwordLabel;
    private JLabel confirmPasswordLabel;

    /**
     * Creates new form RegisterForm
     */
    public RegisterForm() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Register");
        setResizable(false);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(240, 240, 240));
        titleLabel = new JLabel("STUDENT REGISTRATION");
        titleLabel.setFont(new Font("Century Gothic", Font.BOLD, 24));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titlePanel.add(titleLabel);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(new Color(240, 240, 240));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Username label and field
        gbc.gridx = 0;
        gbc.gridy = 0;
        usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        formPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        usernameField = new JTextField(20);
        usernameField.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        usernameField.setPreferredSize(new Dimension(250, 35));
        formPanel.add(usernameField, gbc);
        
        // Email label and field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        formPanel.add(emailLabel, gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        emailField = new JTextField(20);
        emailField.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        emailField.setPreferredSize(new Dimension(250, 35));
        formPanel.add(emailField, gbc);
        
        // Password label and field
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        formPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        passwordField.setPreferredSize(new Dimension(250, 35));
        formPanel.add(passwordField, gbc);
        
        // Confirm Password label and field
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        formPanel.add(confirmPasswordLabel, gbc);
        
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setFont(new Font("Century Gothic", Font.PLAIN, 14));
        confirmPasswordField.setPreferredSize(new Dimension(250, 35));
        formPanel.add(confirmPasswordField, gbc);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(240, 240, 240));
        
        registerButton = new JButton("Register");
        registerButton.setFont(new Font("Century Gothic", Font.BOLD, 14));
        registerButton.setPreferredSize(new Dimension(120, 40));
        registerButton.setBackground(new Color(40, 167, 69));
        registerButton.setForeground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performRegistration();
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Century Gothic", Font.BOLD, 14));
        cancelButton.setPreferredSize(new Dimension(120, 40));
        cancelButton.setBackground(new Color(108, 117, 125));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);
        cancelButton.setBorderPainted(false);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        // Add components to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame
        getContentPane().add(mainPanel);
        
        pack();
        setLocationRelativeTo(null);
        
        // Allow Enter key to trigger registration
        getRootPane().setDefaultButton(registerButton);
    }
    
    private void performRegistration() {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        // Validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Validate email format (basic)
        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid email address.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Validate password match
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(
                this,
                "Passwords do not match. Please try again.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            passwordField.setText("");
            confirmPasswordField.setText("");
            return;
        }
        
        // Validate password length
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(
                this,
                "Password must be at least 6 characters long.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Validate username length
        if (username.length() < 3) {
            JOptionPane.showMessageDialog(
                this,
                "Username must be at least 3 characters long.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Check if username already exists
        if (UserDAO.usernameExists(username)) {
            JOptionPane.showMessageDialog(
                this,
                "Username already exists. Please choose a different username.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Check if email already exists
        if (UserDAO.emailExists(email)) {
            JOptionPane.showMessageDialog(
                this,
                "Email already registered. Please use a different email address.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }
        
        // Register user in database
        boolean success = UserDAO.registerUser(username, email, password);
        
        if (success) {
            JOptionPane.showMessageDialog(
                this,
                "Registration successful! You can now login with your credentials.",
                "Registration Success",
                JOptionPane.INFORMATION_MESSAGE
            );
            
            // Close register form
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Registration failed. Please try again.",
                "Registration Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RegisterForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegisterForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegisterForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegisterForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegisterForm().setVisible(true);
            }
        });
    }
}
