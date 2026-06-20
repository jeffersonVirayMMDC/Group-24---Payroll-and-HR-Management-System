package motorphemployeeapp;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame
 *
 * Creates the application's single JFrame, sets up the CardLayout
 * container, and wires together the screen panels.
 */
public class MainFrame {

    // ─── Prevent instantiation ────────────────────────────────────────────────
    private MainFrame() {}

    // ─── Named keys for the CardLayout ───────────────────────────────────────
    public static final String CARD_LOGIN    = "login";
    public static final String CARD_EMPLOYEE = "employee";
    public static final String CARD_PAYROLL  = "payroll";
    public static final String CARD_HR       = "hr"; 

    /**
     * Constructs the JFrame, populates it with all screen panels,
     * and forces the UI to render correctly.
     */
    public static void build() {
        JFrame frame = new JFrame("MotorPH Payroll Portal");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(820, 640);
        frame.setMinimumSize(new Dimension(760, 580));
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(AppConstants.CLR_BG);

        // Shared CardLayout and its container
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel      = new JPanel(cardLayout);
        cardPanel.setBackground(AppConstants.CLR_BG);

        // Build each screen and add it to the card container
        cardPanel.add(LoginPanel.build(cardLayout, cardPanel), CARD_LOGIN);
        
        // ─── TEAM INTEGRATION FIX ─────────────────────────────────────────────
        // We removed the buggy HRPanel and mapped the HR login directly to 
        // the fully robust EmployeePanel that safely uses DataStore.java
        cardPanel.add(EmployeePanel.build(),                   CARD_HR);
        
        cardPanel.add(PayrollPanel.build(),                    CARD_PAYROLL);
        
        // Note: If you build a read-only screen for regular employees in the future,
        // you would map it to CARD_EMPLOYEE here (e.g., cardPanel.add(ReadOnlyPanel.build(), CARD_EMPLOYEE);)

        frame.add(cardPanel);

        // Start on the login screen
        cardLayout.show(cardPanel, CARD_LOGIN);

        // --- RENDER FORCING COMMANDS ---
        frame.pack(); // Calculates appropriate size based on content
        frame.setVisible(true);
        frame.revalidate(); // Ensures components are positioned
        frame.repaint();    // Ensures components are drawn
    }
}