Group 24 - MotorPH Employee Application
Project Overview
This repository contains the source code and documentation for the MotorPH Employee Application, developed as part of the IT103 course requirements.

Milestone 2: Record Management, Salary Computation, and Data Update
Milestone 2 enhances the application to a fully functional system. It includes the implementation of robust record management (Create, Update, Delete), batch payroll processing via array modules, and comprehensive input validation to ensure a stable, production-ready system.

System Features
Feature 2: Employee Record Management: HR staff can add, view, update, and delete records.

Feature 3: Salary Computation Module: Processes company-wide payroll using parallel array processing, strictly following batch computation rules.

Feature 4: Update and Delete Records: Provides full CRUD support with automatic UI synchronization and file persistence.

How the System Works
Login System
The program starts with a login screen. Access is role-based:

HR Staff: hr_staff / 12345 (Access to full CRUD Employee Management)

Payroll Staff: payroll_staff / 12345 (Access to Payroll Computation)

User Capabilities
HR Staff Access: Can manage the complete employee database. All changes made in the UI are persisted to the CSV file automatically.

Payroll Staff Access: Can trigger a company-wide payroll run. The system uses modular array-based logic to compute gross pay, deductions (SSS, PhilHealth, Pag-IBIG), tax, and net pay for all employees simultaneously.

Data Persistence
The system uses a centralized DataStore to manage CSV files. All modifications (Save/Update/Delete) trigger a safe rewrite of the CSV, ensuring data integrity and preventing corruption.

Files Used
MotorPH_Employee_Details.csv: Central employee database.

Attendance_Record.csv: Time-and-attendance logs.

Payroll_Summary.csv: Generated output for processed payrolls.

Group Members & Contributions
France Arielle Plandaño (lr.faplandano@mmdc.mcl.edu.ph)

Jefferson Viray (lr.jviray@mmdc.mcl.edu.ph)

Marie Anne Omagap (lr.maomagap@mmdc.mcl.edu.ph)

Marjorie Mellan Ragot (lr.mmragot@mmdc.mcl.edu.ph)

Charles Darwin Maraña (lr.cdmarana@mmdc.mcl.edu.ph)
