package motorphemployeeapp;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;

/**
 * EmployeePanel
 * Handles HR employee management: Create, View, Update, and Delete with persistence.
 */
public class EmployeePanel {

    private EmployeePanel() {}

    private static JTextField txtEmpNum, txtFirstName, txtLastName, txtBirthday, txtHourlyRate;
    private static DefaultTableModel tableModel;
    private static JTable table;

    public static JPanel build() {
        JPanel outer = new JPanel(new BorderLayout(0, 0));
        outer.setBackground(AppConstants.CLR_BG);
        outer.setBorder(new EmptyBorder(28, 36, 28, 36));

        // ── Header ────────────────────────────────────────────────────────────
        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setBackground(AppConstants.CLR_BG);
        headerRow.add(UIComponents.sectionHeader("Employee Record Management", 
                      "Create, Update, and Delete employee records"), BorderLayout.WEST);

        JButton btnSignOut = UIComponents.ghostBtn("Sign Out");
        btnSignOut.addActionListener(e -> LoginPanel.signOut());
        headerRow.add(btnSignOut, BorderLayout.EAST);
        outer.add(headerRow, BorderLayout.NORTH);

        // ── Form Panel ────────────────────────────────────────────────────────
        JPanel formPanel = UIComponents.card(new GridBagLayout());
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1.0;
        gc.insets = new Insets(5, 5, 5, 5);

        txtEmpNum = UIComponents.inputField();
        txtFirstName = UIComponents.inputField();
        txtLastName = UIComponents.inputField();
        txtBirthday = UIComponents.inputField();
        txtHourlyRate = UIComponents.inputField();

        addFormRow(formPanel, gc, 0, "Employee Number:", txtEmpNum);
        addFormRow(formPanel, gc, 2, "First Name:", txtFirstName);
        addFormRow(formPanel, gc, 4, "Last Name:", txtLastName);
        addFormRow(formPanel, gc, 6, "Birthday (MM/DD/YYYY):", txtBirthday);
        addFormRow(formPanel, gc, 8, "Hourly Rate:", txtHourlyRate);

        // Action Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        btnPanel.setOpaque(false);
        JButton btnSave = UIComponents.primaryBtn("Save New");
        JButton btnUpdate = UIComponents.primaryBtn("Update");
        JButton btnDelete = UIComponents.primaryBtn("Delete");
        btnPanel.add(btnSave); btnPanel.add(btnUpdate); btnPanel.add(btnDelete);
        
        gc.gridx = 1; gc.gridy = 0; gc.gridheight = 10;
        formPanel.add(btnPanel, gc);

        // ── Table Area ────────────────────────────────────────────────────────
        String[] columns = {"Emp No.", "Last Name", "First Name", "Birthday", "Hourly Rate"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; } // Prevent typing in table
        };
        table = new JTable(tableModel);
        
        for (String[] emp : DataStore.getEmployeeData()) {
            if (emp.length > AppConstants.COL_HOURLY_RATE) {
                tableModel.addRow(new Object[]{
                    emp[AppConstants.COL_EMP_NUM].replace("\"", ""), 
                    emp[AppConstants.COL_LAST_NAME].replace("\"", ""), 
                    emp[AppConstants.COL_FIRST_NAME].replace("\"", ""), 
                    emp[AppConstants.COL_BIRTHDAY].replace("\"", ""), 
                    emp[AppConstants.COL_HOURLY_RATE].replace("\"", "")
                });
            }
        }

        // Selection Listener
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && !e.getValueIsAdjusting()) {
                txtEmpNum.setText(table.getValueAt(row, 0).toString());
                txtLastName.setText(table.getValueAt(row, 1).toString());
                txtFirstName.setText(table.getValueAt(row, 2).toString());
                txtBirthday.setText(table.getValueAt(row, 3).toString());
                txtHourlyRate.setText(table.getValueAt(row, 4).toString());
            }
        });

        // ── Logic: Save, Update, Delete with Persistence ──────────────────────
        btnSave.addActionListener(e -> {
            // --- VALIDATION GUARD ---
            if (txtEmpNum.getText().trim().isEmpty() || txtLastName.getText().trim().isEmpty() || txtFirstName.getText().trim().isEmpty()) {
                UIComponents.showError(outer, "Please fill in all required fields (Employee Number, First Name, Last Name).");
                return;
            }

            String[] newEmp = new String[19]; // Assuming 19 columns total
            for (int i = 0; i < 19; i++) newEmp[i] = ""; // Fill with empty strings to prevent null errors
            
            newEmp[AppConstants.COL_EMP_NUM] = txtEmpNum.getText().trim();
            newEmp[AppConstants.COL_LAST_NAME] = txtLastName.getText().trim();
            newEmp[AppConstants.COL_FIRST_NAME] = txtFirstName.getText().trim();
            newEmp[AppConstants.COL_BIRTHDAY] = txtBirthday.getText().trim();
            newEmp[AppConstants.COL_HOURLY_RATE] = txtHourlyRate.getText().trim();
            
            DataStore.getEmployeeData().add(newEmp);
            tableModel.addRow(new Object[]{txtEmpNum.getText(), txtLastName.getText(), txtFirstName.getText(), txtBirthday.getText(), txtHourlyRate.getText()});
            saveChanges();
            clearForm();
        });

        btnUpdate.addActionListener(e -> {
            // --- VALIDATION GUARD ---
            if (txtEmpNum.getText().trim().isEmpty() || txtLastName.getText().trim().isEmpty() || txtFirstName.getText().trim().isEmpty()) {
                UIComponents.showError(outer, "Please fill in all required fields (Employee Number, First Name, Last Name).");
                return;
            }

            int row = table.getSelectedRow();
            if (row >= 0) {
                String empNum = txtEmpNum.getText().trim();
                for (String[] emp : DataStore.getEmployeeData()) {
                    if (emp[AppConstants.COL_EMP_NUM].replace("\"", "").equals(empNum)) {
                        emp[AppConstants.COL_LAST_NAME] = txtLastName.getText().trim();
                        emp[AppConstants.COL_FIRST_NAME] = txtFirstName.getText().trim();
                        emp[AppConstants.COL_BIRTHDAY] = txtBirthday.getText().trim();
                        emp[AppConstants.COL_HOURLY_RATE] = txtHourlyRate.getText().trim();
                        break;
                    }
                }
                tableModel.setValueAt(txtLastName.getText().trim(), row, 1);
                tableModel.setValueAt(txtFirstName.getText().trim(), row, 2);
                tableModel.setValueAt(txtBirthday.getText().trim(), row, 3);
                tableModel.setValueAt(txtHourlyRate.getText().trim(), row, 4);
                saveChanges();
                clearForm();
                table.clearSelection();
            } else {
                UIComponents.showError(outer, "Please select an employee from the table to update.");
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int confirm = JOptionPane.showConfirmDialog(outer, "Are you sure you want to delete this record?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String empNum = table.getValueAt(row, 0).toString();
                    DataStore.getEmployeeData().removeIf(emp -> emp[AppConstants.COL_EMP_NUM].replace("\"", "").equals(empNum));
                    tableModel.removeRow(row);
                    saveChanges();
                    clearForm();
                }
            } else {
                UIComponents.showError(outer, "Please select an employee from the table to delete.");
            }
        });

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formPanel, UIComponents.scrollPane(table));
        split.setDividerLocation(350);
        outer.add(split, BorderLayout.CENTER);
        return outer;
    }

    private static void saveChanges() {
        try {
            DataStore.saveEmployeesToFile();
            UIComponents.showInfo(null, "Success", "Changes saved to file successfully.");
        } catch (IOException ex) {
            UIComponents.showError(null, "Error saving file: " + ex.getMessage());
        }
    }

    private static void clearForm() {
        txtEmpNum.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtBirthday.setText("");
        txtHourlyRate.setText("");
    }

    private static void addFormRow(JPanel p, GridBagConstraints gc, int y, String label, JTextField field) {
        gc.gridx = 0; gc.gridy = y;
        p.add(UIComponents.label(label), gc);
        gc.gridy = y + 1;
        p.add(field, gc);
    }
}