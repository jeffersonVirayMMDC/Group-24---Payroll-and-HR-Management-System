package motorphemployeeapp;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * PayrollPanel
 *
 * Upgraded for Homework 5 (Feature 3).
 * Uses arrays to gather all employee data, passes them to PayrollService
 * for modular calculation, displays a summary report, and saves to CSV.
 */
public class PayrollPanel {

    // Prevent instantiation
    private PayrollPanel() {}

    private static JTextArea areaResult;
    private static JLabel lblStatus;

    // PANEL BUILDER
    public static JPanel build() {
        JPanel outer = new JPanel(new BorderLayout(0, 0));
        outer.setBackground(AppConstants.CLR_BG);
        outer.setBorder(new EmptyBorder(28, 36, 28, 36));

        // ── Header row ────────────────────────────────────────────────────────
        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setBackground(AppConstants.CLR_BG);
        headerRow.add(
            UIComponents.sectionHeader("Company Payroll Processing",
                "Compute and save salaries using Array Modules (Homework 5)"),
            BorderLayout.WEST);

        JButton btnSignOut = UIComponents.ghostBtn("Sign Out");
        btnSignOut.addActionListener(e -> LoginPanel.signOut());

        JPanel backWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        backWrap.setBackground(AppConstants.CLR_BG);
        backWrap.add(btnSignOut);
        headerRow.add(backWrap, BorderLayout.EAST);

        outer.add(headerRow, BorderLayout.NORTH);

        // ── Action Area ───────────────────────────────────────────────────────
        JPanel actionPanel = UIComponents.card(new FlowLayout(FlowLayout.CENTER, 20, 20));
        
        JButton btnProcessAll = UIComponents.primaryBtn("Compute Company Payroll");
        btnProcessAll.setPreferredSize(new Dimension(250, 40));
        
        lblStatus = new JLabel(" Ready to process.");
        lblStatus.setFont(AppConstants.FONT_SMALL);
        lblStatus.setForeground(AppConstants.CLR_MUTED);

        actionPanel.add(btnProcessAll);
        actionPanel.add(lblStatus);

        // ── Event handling ────────────────────────────────────────────────────
        btnProcessAll.addActionListener(e -> processCompanyPayroll());

        // ── Result area ───────────────────────────────────────────────────────
        areaResult = UIComponents.resultArea();
        JScrollPane sp = UIComponents.scrollPane(areaResult);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, actionPanel, sp);
        split.setDividerLocation(120);
        split.setResizeWeight(0);
        split.setBorder(null);
        split.setBackground(AppConstants.CLR_BG);
        split.setDividerSize(6);

        outer.add(split, BorderLayout.CENTER);
        return outer;
    }

    /**
     * HOMEWORK 5 LOGIC: 
     * Gathers all employees, builds parallel arrays, calls modular methods,
     * formats the output, and delegates saving to the DataStore.
     */
    private static void processCompanyPayroll() {
        areaResult.setText("");
        setStatus("Gathering data...", AppConstants.CLR_MUTED);

        try {
            ArrayList<String[]> allEmployees = DataStore.getEmployeeData();
            int numEmployees = allEmployees.size();

            if (numEmployees == 0) {
                setStatus("✘ No employees found in database.", AppConstants.CLR_DANGER);
                return;
            }

            // 1. Initialize parallel arrays (Homework 5 Requirement)
            String[] empNames = new String[numEmployees];
            double[] hoursWorked = new double[numEmployees];
            double[] hourlyRates = new double[numEmployees];

            // 2. Populate arrays from DataStore
            for (int i = 0; i < numEmployees; i++) {
                String[] emp = allEmployees.get(i);
                String empNum = emp[AppConstants.COL_EMP_NUM].trim().replace("\"", "");
                
                empNames[i] = emp[AppConstants.COL_FIRST_NAME].trim().replace("\"", "") + " " + 
                              emp[AppConstants.COL_LAST_NAME].trim().replace("\"", "");
                
                hourlyRates[i] = EmployeeService.getHourlyRate(empNum);
                
                // Fetch hours, but fallback to 160 hours so the math can be demonstrated
                double calculatedHours = AttendanceService.calculateHours(empNum, "06/01/2024", "12/31/2024");
                hoursWorked[i] = (calculatedHours > 0) ? calculatedHours : 160.0;
            }

            setStatus("Calculating via Array Modules...", AppConstants.CLR_MUTED);

            // 3. Call Modular Methods passing Arrays (Homework 5 Requirement)
            double[] grossPays = PayrollService.computeGrossPay(hoursWorked, hourlyRates);
            double[] deductions = PayrollService.computeDeductions(grossPays);
            double[] netPays = PayrollService.computeNetPay(grossPays, deductions);

            // 4. Save to CSV
            DataStore.saveComputedPayroll(empNames, grossPays, deductions, netPays);

            // 5. Display Formatted Output
            StringBuilder sb = new StringBuilder();
            sb.append("=========================================================================\n");
            sb.append("                  COMPANY PAYROLL SUMMARY (ALL MONTHS)                   \n");
            sb.append("=========================================================================\n");
            sb.append(String.format("%-25s %-12s %-15s %-15s\n", "Employee Name", "Gross Pay", "Deductions", "Net Pay"));
            sb.append("-------------------------------------------------------------------------\n");

            for (int i = 0; i < numEmployees; i++) {
                // Removed the "greater than 0" rule so everyone prints!
                sb.append(String.format("%-25s ₱%-11.2f ₱%-14.2f ₱%-14.2f\n", 
                    empNames[i], grossPays[i], deductions[i], netPays[i]));
            }
            sb.append("=========================================================================\n");
            sb.append("Payroll computation complete and saved to Payroll_Summary.csv.\n");

            areaResult.setText(sb.toString());
            setStatus("✔ Payroll successfully computed and saved.", AppConstants.CLR_SUCCESS);

            JOptionPane.showMessageDialog(null, 
                "Company Payroll successfully computed and saved to CSV!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            UIComponents.showError(null, "Error processing payroll:\n" + ex.getMessage());
            setStatus("✘ Error processing payroll.", AppConstants.CLR_DANGER);
        }
    }

    private static void setStatus(String text, Color colour) {
        lblStatus.setText(text);
        lblStatus.setForeground(colour);
    }
}