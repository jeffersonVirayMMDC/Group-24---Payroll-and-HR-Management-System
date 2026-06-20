package motorphemployeeapp;

import javax.swing.*;

/**
 * Main
 *
 * Application entry point. Loads the CSV data files into memory via DataStore
 * and schedules the GUI construction on the Event Dispatch Thread (EDT).
 */
public class Main {

    private Main() {}

    public static void main(String[] args) {

        // Load CSV data with basic error handling
        try {
            DataStore.loadEmployeeData();
            DataStore.loadAttendanceData();
        } catch (Exception e) {
            // This prevents a "white screen" or crash if the CSVs are missing
            System.err.println("CRITICAL ERROR: Could not load data files: " + e.getMessage());
            JOptionPane.showMessageDialog(null, 
                "Application failed to load data files. Please check the directory.", 
                "Startup Error", 
                JOptionPane.ERROR_MESSAGE);
            return; // Stop the application if data can't be loaded
        }

        // Build and show the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            MainFrame.build();
        });
    }
}