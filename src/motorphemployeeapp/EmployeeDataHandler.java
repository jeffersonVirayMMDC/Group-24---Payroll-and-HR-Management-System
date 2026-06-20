package motorphemployeeapp;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

/**
 * EmployeeDataHandler
 * * Responsible for writing new employee records to the CSV file.
 */
public class EmployeeDataHandler {

    // Prevent instantiation
    private EmployeeDataHandler() {}

    /**
     * Appends a new employee record to the CSV file and reloads the DataStore.
     */
    public static void saveNewEmployee(String empNum, String lastName, String firstName, String birthday, String hourlyRate) throws IOException {
        
        // Step 1: Create an array of 19 columns (Indexes 0 through 18)
        String[] newRow = new String[19];

        // Fill the array with empty strings so we don't accidentally write "null" to the file
        for (int i = 0; i < newRow.length; i++) {
            newRow[i] = "";
        }

        // Step 2: Insert our data into the exact correct columns
        newRow[AppConstants.COL_EMP_NUM] = empNum;
        newRow[AppConstants.COL_LAST_NAME] = lastName;
        newRow[AppConstants.COL_FIRST_NAME] = firstName;
        newRow[AppConstants.COL_BIRTHDAY] = birthday;
        newRow[AppConstants.COL_HOURLY_RATE] = hourlyRate;

        // Step 3: Join the array together with commas
        String csvLine = String.join(",", newRow);

        // Step 4: Append the formatted string to the file using try-with-resources
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(AppConstants.EMPLOYEE_FILE, true))) {
            writer.write(csvLine);
            writer.newLine();
        }

        // Step 5: CRITICAL! Refresh the DataStore so the new employee is instantly loaded into memory
        DataStore.loadEmployeeData();
    }
}