// Mock structures from the PowerPoint slide so the code compiles
class CleanRecord { 
    int[] revenue = new int[100]; 
    int[] expense = new int[100]; 
}

class CleanEmployee { 
    void update() { 
        System.out.println("Employee record cleanly updated in database."); 
    } 
}

class CleanExpenseTypes { 
    int[] type1 = new int[12]; 
    int[] type2 = new int[12]; 
    int[] type3 = new int[12]; 
}

public class IndividualExerciseAfter {
    private static final int MAX_RECORDS = 100;
    private static final int MONTHS_IN_YEAR = 12;
    private static final double QUARTERLY_MULTIPLIER = 4.0;
    
    private int[][] corpExpense = new int[5][MAX_RECORDS];

    public void updateCorporateDatabase(CleanEmployee empRec) {
        empRec.update();
    }

    // Functional Cohesion: Routine initializes and zeroes out local structure limits
    public void initializeFinancialRecords(CleanRecord inputRec, int currentQuarter) {
        for (int i = 0; i < MAX_RECORDS; i++) {
            inputRec.revenue[i] = 0;
            inputRec.expense[i] = corpExpense[currentQuarter][i];
        }
    }

    public double calculateEstimatedRevenue(double ytdRevenue, int currentQuarter) {
        if (currentQuarter == 0) {
            throw new IllegalArgumentException("Quarter cannot be zero to avoid division by zero.");
        }
        return (ytdRevenue * QUARTERLY_MULTIPLIER) / currentQuarter;
    }

    // Functional Cohesion: Fixes the missing loops using a clean switch statement
    public int[] calculateMonthlyProfit(int expenseType, int[] revenue, CleanExpenseTypes expense) {
        int[] monthlyProfit = new int[MONTHS_IN_YEAR];
        int[] selectedExpenseType;

        switch (expenseType) {
            case 1: selectedExpenseType = expense.type1; break;
            case 2: selectedExpenseType = expense.type2; break;
            case 3: selectedExpenseType = expense.type3; break;
            default: selectedExpenseType = expense.type1;
        }

        for (int i = 0; i < MONTHS_IN_YEAR; i++) {
            monthlyProfit[i] = revenue[i] - selectedExpenseType[i];
        }
        return monthlyProfit;
    }

    public static void main(String[] args) {
        IndividualExerciseAfter refactoredSystem = new IndividualExerciseAfter();
        
        CleanRecord record = new CleanRecord();
        CleanEmployee employee = new CleanEmployee();
        CleanExpenseTypes structures = new CleanExpenseTypes();
        int[] globalRevenue = new int[12];

        System.out.println("--- Running AFTER Refactoring ---");
        
        refactoredSystem.initializeFinancialRecords(record, 2);
        refactoredSystem.updateCorporateDatabase(employee);
        
        double estimatedRev = refactoredSystem.calculateEstimatedRevenue(50000.0, 2);
        System.out.println("Calculated Estimated Revenue: " + estimatedRev);
        
        // Testing Expense Type 2 which was broken before
        int[] profits = refactoredSystem.calculateMonthlyProfit(2, globalRevenue, structures);
        System.out.println("Successfully computed array profits for Type 2 using refactored loop!");
    }
}