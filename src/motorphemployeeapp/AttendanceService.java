package motorphemployeeapp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * AttendanceService
 * * Handles time-and-attendance calculations.
 * Relies on AppConstants for file names and column indexes.
 */
public class AttendanceService {

    private AttendanceService() {}

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("H:mm");
    
    // Business-hour boundaries
    private static final LocalTime WORK_START  = LocalTime.of(8,  0);
    private static final LocalTime WORK_END    = LocalTime.of(17, 0);
    private static final LocalTime GRACE_LIMIT = LocalTime.of(8, 10);

    public static double calculateHours(String empNum, String startDate, String endDate) throws Exception {
        double total = 0;
        LocalDate start = LocalDate.parse(startDate, DATE_FORMAT);
        LocalDate end   = LocalDate.parse(endDate,   DATE_FORMAT);

        ArrayList<String[]> attendance = DataStore.getAttendanceData();

        for (String[] row : attendance) {
            // Use indices from AppConstants
            if (row == null || row.length <= AppConstants.ATT_LOGOUT) continue;
            
            String rowEmpNum = row[AppConstants.ATT_EMP_NUM].trim();
            if (!rowEmpNum.equals(empNum)) continue;

            LocalDate workDate = LocalDate.parse(row[AppConstants.ATT_DATE].trim(), DATE_FORMAT);
            if (workDate.isBefore(start) || workDate.isAfter(end)) continue;

            LocalTime login  = LocalTime.parse(row[AppConstants.ATT_LOGIN ].trim(), TIME_FORMAT);
            LocalTime logout = LocalTime.parse(row[AppConstants.ATT_LOGOUT].trim(), TIME_FORMAT);
            
            total += calculateDailyHours(login, logout);
        }
        return total;
    }

    public static double calculateDailyHours(LocalTime login, LocalTime logout) {
        if (!login.isAfter(GRACE_LIMIT)) login = WORK_START;
        if (logout.isAfter(WORK_END)) logout = WORK_END;
        
        double hours = Duration.between(login, logout).toMinutes() / 60.0 - 1.0;
        return Math.max(hours, 0);
    }
}