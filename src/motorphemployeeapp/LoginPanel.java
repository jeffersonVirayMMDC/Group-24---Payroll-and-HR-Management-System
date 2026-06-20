package motorphemployeeapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * LoginPanel
 * * Handles the authentication interface. Validates user credentials
 * and switches the CardLayout to the appropriate employee/payroll/HR dashboard.
 */
public class LoginPanel {

    // UI Components
    private static JTextField txtUsername;
    private static JPasswordField txtPassword;
    private static JLabel lblError;
    private static CardLayout cardLayout;
    private static JPanel cardPanel;

    private LoginPanel() {}

    /**
     * Builds the login UI using GridBagLayout and returns the panel.
     */
    public static JPanel build(CardLayout layout, JPanel cards) {
        cardLayout = layout;
        cardPanel = cards;

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(AppConstants.CLR_BG);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        // Initialize UI components using the UIComponents factory
        txtUsername = UIComponents.inputField();
        txtPassword = UIComponents.passwordField();
        
        lblError = new JLabel(" ");
        lblError.setForeground(AppConstants.CLR_DANGER);
        
        JButton btnLogin = UIComponents.primaryBtn("Sign In");
        btnLogin.addActionListener(e -> handleLogin());

        // Add components to the GridBagLayout
        gbc.gridy = 0;
        outer.add(UIComponents.label("Username:"), gbc);
        gbc.gridy = 1;
        outer.add(txtUsername, gbc);
        
        gbc.gridy = 2;
        outer.add(UIComponents.label("Password:"), gbc);
        gbc.gridy = 3;
        outer.add(txtPassword, gbc);
        
        gbc.gridy = 4;
        outer.add(btnLogin, gbc);
        
        gbc.gridy = 5;
        outer.add(lblError, gbc);

        return outer;
    }

    private static void handleLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword()).trim();

        try {
            if (user.isEmpty() || pass.isEmpty()) {
                throw new IllegalArgumentException("Username and password cannot be empty.");
            }

            // ─── TEAM INTEGRATION ROUTING & SECURITY ──────────────────────────────
            if (user.equals("hr_staff") && pass.equals("12345")) {
                lblError.setText(" ");
                cardLayout.show(cardPanel, MainFrame.CARD_HR); // Routes perfectly to the CRUD EmployeePanel
                
            } else if (user.equals("payroll_staff") && pass.equals("12345")) {
                lblError.setText(" ");
                cardLayout.show(cardPanel, MainFrame.CARD_PAYROLL);
                
            } else if (user.equals("employee") && pass.equals("12345")) {
                // SECURITY FIX: Regular employees should not access the HR CRUD panel.
                throw new SecurityException("Employee portal is under construction.");
                
            } else {
                throw new SecurityException("Incorrect username or password.");
            }
            
        } catch (IllegalArgumentException | SecurityException ex) {
            lblError.setText(ex.getMessage());
            txtPassword.setText("");
        }
    }

    public static void signOut() {
        if (txtUsername != null) txtUsername.setText("");
        if (txtPassword != null) txtPassword.setText("");
        if (lblError != null) lblError.setText(" ");
        if (cardLayout != null) cardLayout.show(cardPanel, MainFrame.CARD_LOGIN);
    }
}