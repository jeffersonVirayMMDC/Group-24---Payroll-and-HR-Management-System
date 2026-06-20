package motorphemployeeapp;

/**
 * PayrollService
 *
 * Upgraded for Feature 3 (Milestone 2).
 * Performs all monetary calculations using Array Parameters to process 
 * the entire company batch simultaneously, satisfying the strict 
 * array module requirements.
 */
public class PayrollService {

    // Prevent instantiation
    private PayrollService() {}

    /**
     * 1. GROSS PAY (Array Module)
     */
    public static double[] computeGrossPay(double[] hoursWorked, double[] hourlyRates) {
        double[] grossPays = new double[hoursWorked.length];
        for (int i = 0; i < hoursWorked.length; i++) {
            grossPays[i] = hoursWorked[i] * hourlyRates[i];
        }
        return grossPays;
    }

    /**
     * 2. SSS CONTRIBUTION (Array Module)
     */
    public static double[] computeSSS(double[] grossPays) {
        double[] sss = new double[grossPays.length];
        for (int i = 0; i < grossPays.length; i++) {
            double gross = grossPays[i];
            if (gross < 3250) {
                sss[i] = 135.00; 
            } else if (gross >= 24750) {
                sss[i] = 1125.00; 
            } else {
                int bracket = (int) ((gross - 3250) / 500);
                sss[i] = 157.5 + (bracket * 22.5);
            }
        }
        return sss;
    }

    /**
     * 3. PHILHEALTH PREMIUM (Array Module)
     */
    public static double[] computePhilHealth(double[] grossPays) {
        double[] ph = new double[grossPays.length];
        for (int i = 0; i < grossPays.length; i++) {
            double totalPremium = Math.min(grossPays[i] * 0.03, 1800.00);
            ph[i] = totalPremium / 2; // employee pays half
        }
        return ph;
    }

    /**
     * 4. PAG-IBIG CONTRIBUTION (Array Module)
     */
    public static double[] computePagIBIG(double[] grossPays) {
        double[] pi = new double[grossPays.length];
        for (int i = 0; i < grossPays.length; i++) {
            double gross = grossPays[i];
            double contribution;
            if (gross >= 1000 && gross <= 1500) {
                contribution = gross * 0.01;
            } else {
                contribution = gross * 0.02;
            }
            pi[i] = Math.min(contribution, 100.00); 
        }
        return pi;
    }

    /**
     * 5. WITHHOLDING TAX (Array Module)
     */
    public static double[] computeTax(double[] taxableIncomes) {
        double[] tax = new double[taxableIncomes.length];
        for (int i = 0; i < taxableIncomes.length; i++) {
            double income = taxableIncomes[i];
            if (income <= 20832) {
                tax[i] = 0;
            } else if (income <= 33333) {
                tax[i] = (income - 20833) * 0.20;
            } else if (income <= 66667) {
                tax[i] = 2500 + (income - 33333) * 0.25;
            } else if (income <= 166667) {
                tax[i] = 10833 + (income - 66667) * 0.30;
            } else if (income <= 666667) {
                tax[i] = 40833.33 + (income - 166667) * 0.32;
            } else {
                tax[i] = 200833.33 + (income - 666667) * 0.35;
            }
        }
        return tax;
    }

    /**
     * 6. TOTAL DEDUCTIONS (Array Module)
     * Orchestrates the mandatory deduction arrays and sums them.
     */
    public static double[] computeDeductions(double[] grossPays) {
        int numEmployees = grossPays.length;
        double[] totalDeductions = new double[numEmployees];
        
        // Generate deduction arrays using the required methods
        double[] sss = computeSSS(grossPays);
        double[] philHealth = computePhilHealth(grossPays);
        double[] pagIbig = computePagIBIG(grossPays);
        
        // Generate taxable income array needed for tax computation
        double[] taxableIncomes = new double[numEmployees];
        for (int i = 0; i < numEmployees; i++) {
            taxableIncomes[i] = grossPays[i] - (sss[i] + philHealth[i] + pagIbig[i]);
        }
        
        // Generate tax array
        double[] taxes = computeTax(taxableIncomes);

        // Sum them all up into the final deductions array
        for (int i = 0; i < numEmployees; i++) {
            totalDeductions[i] = sss[i] + philHealth[i] + pagIbig[i] + taxes[i];
        }
        
        return totalDeductions;
    }

    /**
     * 7. NET PAY (Array Module)
     */
    public static double[] computeNetPay(double[] grossPays, double[] totalDeductions) {
        double[] netPays = new double[grossPays.length];
        for (int i = 0; i < grossPays.length; i++) {
            netPays[i] = grossPays[i] - totalDeductions[i];
            
            // Floor at zero to prevent negative paychecks
            if (netPays[i] < 0) {
                netPays[i] = 0;
            }
        }
        return netPays;
    }
}