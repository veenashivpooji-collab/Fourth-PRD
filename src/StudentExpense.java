
import java.util.Scanner;

public class StudentExpense {

    // Instance variables
    String studentName;
    double dailyBudget;
    double foodExpense;
    double travelExpense;
    double studyExpense;
    double otherExpense;

    // Calculate total expense
    double calculateTotalExpense() {
        return foodExpense + travelExpense + studyExpense + otherExpense;
    }

    // Calculate remaining amount
    double calculateRemainingAmount() {
        return dailyBudget - calculateTotalExpense();
    }

    // Check whether expense is within budget
    boolean isWithinBudget() {
        return calculateTotalExpense() <= dailyBudget;
    }

    // Calculate exceeded amount
    double calculateExceededAmount() {
        if (calculateTotalExpense() > dailyBudget) {
            return calculateTotalExpense() - dailyBudget;
        } else {
            return 0;
        }
    }

    // Get budget status
    String getBudgetStatus() {
        double totalExpense = calculateTotalExpense();

        if (totalExpense < dailyBudget) {
            return "Within Budget";
        } else if (totalExpense == dailyBudget) {
            return "Budget Fully Used";
        } else {
            return "Budget Exceeded";
        }
    }

    // Display expense report
    void displayExpenseReport() {
        double totalExpense = calculateTotalExpense();

        System.out.println("\n---------- DAILY EXPENSE REPORT ----------");
        System.out.println("Student Name      : " + studentName);
        System.out.println("Daily Budget      : " + dailyBudget);
        System.out.println("Food Expense      : " + foodExpense);
        System.out.println("Travel Expense    : " + travelExpense);
        System.out.println("Study Expense     : " + studyExpense);
        System.out.println("Other Expense     : " + otherExpense);
        System.out.println("Total Expense     : " + totalExpense);

        if (isWithinBudget()) {
            System.out.println("Remaining Amount  : " + calculateRemainingAmount());
        } else {
            System.out.println("Exceeded Amount   : " + calculateExceededAmount());
        }

        System.out.println("Budget Status     : " + getBudgetStatus());
        System.out.println("------------------------------------------");
    }

    // Main method
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create StudentExpense object
        StudentExpense student = new StudentExpense();

        // Accept student name
        System.out.print("Enter student name: ");
        student.studentName = scanner.nextLine();

        // Accept daily budget
        do {
            System.out.print("Enter daily budget: ");
            student.dailyBudget = scanner.nextDouble();

            if (student.dailyBudget < 0) {
                System.out.println("Budget cannot be negative. Please enter again.");
            }
        } while (student.dailyBudget < 0);

        // Accept food expense
        do {
            System.out.print("Enter food expense: ");
            student.foodExpense = scanner.nextDouble();

            if (student.foodExpense < 0) {
                System.out.println("Expense cannot be negative. Please enter again.");
            }
        } while (student.foodExpense < 0);

        // Accept travel expense
        do {
            System.out.print("Enter travel expense: ");
            student.travelExpense = scanner.nextDouble();

            if (student.travelExpense < 0) {
                System.out.println("Expense cannot be negative. Please enter again.");
            }
        } while (student.travelExpense < 0);

        // Accept study expense
        do {
            System.out.print("Enter study expense: ");
            student.studyExpense = scanner.nextDouble();

            if (student.studyExpense < 0) {
                System.out.println("Expense cannot be negative. Please enter again.");
            }
        } while (student.studyExpense < 0);

        // Accept other expense
        do {
            System.out.print("Enter other expense: ");
            student.otherExpense = scanner.nextDouble();

            if (student.otherExpense < 0) {
                System.out.println("Expense cannot be negative. Please enter again.");
            }
        } while (student.otherExpense < 0);

        // Display report
        student.displayExpenseReport();

        // Close scanner
        scanner.close();
    }
}
