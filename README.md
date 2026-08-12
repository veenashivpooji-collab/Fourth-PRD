Student Daily Expense Tracker

# Project Description

Student Daily Expense Tracker is a simple Java console application that helps students track their daily expenses based on a fixed daily budget.

The application accepts the student's name, daily budget, and different categories of expenses. It calculates the total expense, remaining amount or exceeded amount, and displays the overall budget status.

# Objectives
Practice creating Java classes and objects.
Learn how to declare and use instance variables.
Accept user input using Scanner.
Create and call methods.
Understand different return types such as double, boolean, String, and void.
Perform arithmetic calculations.
Use if-else conditions.
Separate input, calculation, decision-making, and output.

# Technologies Used
Programming Language: Java
Input: Scanner
Application Type: Console-based application

# Project Structure
StudentExpense/
│
├── StudentExpense.java
└── README.md

# Features

The application provides the following features:

Accepts student name.
Accepts daily budget.
Accepts food expense.
Accepts travel expense.
Accepts study-related expense.
Accepts other expenses.
Calculates total expense.
Calculates remaining amount.
Calculates exceeded amount.
Checks whether the expense is within the budget.
Displays the budget status.
Generates a complete expense report.
# Methods Used
calculateTotalExpense()

Calculates the total amount spent by the student.

Total Expense =
Food Expense + Travel Expense + Study Expense + Other Expense

Return type: double

calculateRemainingAmount()

Calculates the amount remaining from the daily budget.

Remaining Amount = Daily Budget - Total Expense

Return type: double

isWithinBudget()

Checks whether the total expense is within the daily budget.

Return type: boolean

Returns:

true if the expense is less than or equal to the budget.
false if the expense is greater than the budget.
calculateExceededAmount()

Calculates the amount spent above the daily budget.

Exceeded Amount = Total Expense - Daily Budget

If the budget is not exceeded, it returns 0.

Return type: double

getBudgetStatus()

Returns the appropriate budget status:

Within Budget
Budget Fully Used
Budget Exceeded

Return type: String

displayExpenseReport()

Displays all student and expense details in a formatted report.

Return type: void

# Input Order

The application accepts input in this order:

Student name
Daily budget
Food expense
Travel expense
Study expense
Other expense

 # Budget Conditions
Condition	Budget Status
Total Expense < Daily Budget	Within Budget
Total Expense = Daily Budget	Budget Fully Used
Total Expense > Daily Budget	Budget Exceeded

 # How to Run
Step 1: Compile the program

Open Command Prompt or Terminal in the project folder and run:

javac StudentExpense.java
Step 2: Run the program
java StudentExpense

# Sample Input
Enter student name: Ananya
Enter daily budget: 500
Enter food expense: 150
Enter travel expense: 80
Enter study expense: 100
Enter other expense: 50
 
 # Sample Output
---------- DAILY EXPENSE REPORT ----------
Student Name      : Ananya
Daily Budget      : 500.0
Food Expense      : 150.0
Travel Expense    : 80.0
Study Expense     : 100.0
Other Expense     : 50.0
Total Expense     : 380.0
Remaining Amount  : 120.0
Budget Status     : Within Budget
------------------------------------------
 Test Cases
Test Case 1 — Within Budget
Budget: 500
Food: 150
Travel: 80
Study: 100
Other: 50

Expected:

Total Expense: 380.0
Remaining Amount: 120.0
Budget Status: Within Budget
Test Case 2 — Budget Fully Used
Budget: 400
Food: 150
Travel: 100
Study: 100
Other: 50

Expected:

Total Expense: 400.0
Remaining Amount: 0.0
Budget Status: Budget Fully Used
Test Case 3 — Budget Exceeded
Budget: 300
Food: 140
Travel: 90
Study: 80
Other: 40

Expected:

Total Expense: 350.0
Exceeded Amount: 50.0
Budget Status: Budget Exceeded