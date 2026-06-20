package motorphemployeeapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * DataStore
 * Owns the in-memory copies of the CSV files and handles file persistence.
 */
public class DataStore {

    private DataStore() {}

    private static ArrayList<String[]> employeeData   = new ArrayList<>();
    private static ArrayList<String[]> attendanceData = new ArrayList<>();

    public static void loadEmployeeData() {
        employeeData.clear();
        File file = new File(AppConstants.EMPLOYEE_FILE);
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] row = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                employeeData.add(row);
            }
        } catch (IOException e) {
            System.out.println("Error reading employee file: " + e.getMessage());
        }
    }

    /**
     * PERMANENCE: Safely writes current ArrayList state back to CSV.
     * Handles commas and quotes within data fields to prevent corruption.
     */
    public static void saveEmployeesToFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(AppConstants.EMPLOYEE_FILE))) {
            // Write CSV Header
            writer.write("Employee Number,Last Name,First Name,Birthday,Address,Phone,SSS,Philhealth,TIN,Pagibig,Status,Position,Supervisor,Basic Salary,Rice Subsidy,Phone Allowance,Clothing Allowance,Gross Semi-Monthly Rate,Hourly Rate");
            writer.newLine();

            for (String[] emp : employeeData) {
                for (int i = 0; i < emp.length; i++) {
                    String field = emp[i] == null ? "" : emp[i];
                    // If field contains commas or quotes, wrap in quotes and escape internal quotes
                    if (field.contains(",") || field.contains("\"")) {
                        field = "\"" + field.replace("\"", "\"\"") + "\"";
                    }
                    writer.write(field);
                    if (i < emp.length - 1) writer.write(",");
                }
                writer.newLine();
            }
        }
    }

    public static void loadAttendanceData() {
        attendanceData.clear();
        File file = new File(AppConstants.ATTENDANCE_FILE);
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                attendanceData.add(line.split(","));
            }
        } catch (IOException e) {
            System.out.println("Error reading attendance file: " + e.getMessage());
        }
    }

    public static ArrayList<String[]> getEmployeeData() { return employeeData; }
    public static ArrayList<String[]> getAttendanceData() { return attendanceData; }

    public static void saveComputedPayroll(String[] empNames, double[] grossPays, double[] deductions, double[] netPays) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Payroll_Summary.csv"))) {
            writer.write("Employee Name,Gross Pay,Deductions,Net Pay");
            writer.newLine();
            for (int i = 0; i < empNames.length; i++) {
                if (grossPays[i] > 0) {
                    writer.write(String.format("%s,%.2f,%.2f,%.2f", empNames[i], grossPays[i], deductions[i], netPays[i]));
                    writer.newLine();
                }
            }
        }
    }
}