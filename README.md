Here is the finalized README.md content, formatted perfectly for your GitHub repository. You can simply copy this entire block and paste it into your README.md file.

Group 24 - MotorPH Employee Application
Project Overview
This repository contains the official Milestone 2 submission for the MotorPH Employee Application. This final consolidated version successfully implements Features 2, 3, and 4, ensuring that all modules function cohesively as one complete system with strict adherence to Object-Oriented Programming (OOP) principles and the CAMU grading rubric.

✅ Feature Implementation & Requirements Checklist
Feature 2: Employee Record Management
[x] Data Loading: Successfully loads employee data from MotorPH_Employee_Details.csv.

[x] Data Parsing: Handles complex CSV structures, including safely parsing addresses with internal commas using quote-wrapping algorithms.

[x] Data Display: Displays records comprehensively across modular UI panels.

Feature 3: Salary Computation Module
[x] Strict Array Parameters: Fully complies with Homework 5 constraints. All calculation methods inside PayrollService.java receive data exclusively as double[] array parameters and return computed double[] arrays.

[x] Modularity and Integration: All salary computation logic is strictly isolated in PayrollService.java. The PayrollPanel.java GUI only collects inputs and displays outputs.

[x] Validation & Error Handling: Implements robust try-catch blocks. Prevents computation if data is missing or invalid, using JOptionPane to display descriptive warnings.

Feature 4: Update and Delete Records
[x] Record Selection (JTable): Features a fully interactive JTable with a ListSelectionListener. Clicking any row instantly populates the editable form fields.

[x] Update Records: Allows users to modify information and updates the table view in real-time.

[x] Delete Records: Includes a "Delete" button protected by a JOptionPane confirmation prompt.

[x] Data Persistence (CSV Rewriting): Any update or deletion triggers DataStore.java to safely rewrite the entire CSV file, ensuring data integrity.

[x] Input Validation: Strictly prevents saving or updating if any required field is missing or contains invalid input.

🏆 Alignment with Official MS2 Rubric (Advanced Tier)
Functional Suitability: All required features integrate smoothly as a single system. Data consistency is maintained between the GUI memory and the physical CSV file via DataStore.java.

Usability: The interface is built using a custom factory class (UIComponents.java), ensuring intuitive, consistent UI behavior across all modules.

Modularity, Design, and Syntax: Demonstrates strict Separation of Concerns. Record handling, salary computation, and file persistence are cleanly separated into reusable classes.

Maintainability: The app avoids unnecessary repetition and is architected for future extension.

🧪 Testing Guide for Mentors
To evaluate this application locally:

Clone the repository and open the project in Apache NetBeans.

Note that the necessary .csv data files are correctly located in the project root directory.

Click Run.

Test 1: HR Record Management (Feature 4 CRUD)
Login: hr_staff / 12345

Test Table Selection: Click any row in the JTable to watch the text boxes populate.

Test Validation: Clear the "First Name" box and attempt to click Update. Observe the validation error preventing a blank save.

Test Persistence: Update an employee's Hourly Rate, then view the physical MotorPH_Employee_Details.csv file to verify the rewrite was successful.

Test 2: Salary Computation (Feature 3 Arrays)
Login: payroll_staff / 12345

Test Computation: Click "Compute Company Payroll".

Verification: The system will dynamically pull the latest data arrays, execute the batch math logic via PayrollService, and output a formatted company payslip. Check Payroll_Summary.csv in the root folder to verify successful batch saving.

Group Members & Contributions
France Arielle Plandaño (lr.faplandano@mmdc.mcl.edu.ph)

Jefferson Viray (lr.jviray@mmdc.mcl.edu.ph)

Marie Anne Omagap (lr.maomagap@mmdc.mcl.edu.ph)

Marjorie Mellan Ragot (lr.mmragot@mmdc.mcl.edu.ph)

Charles Darwin Maraña (lr.cdmarana@mmdc.mcl.edu.ph)
