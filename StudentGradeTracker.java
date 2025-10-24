import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentGradeTracker {

    // ArrayList to store the grades. Using Integer objects for flexibility.
    private ArrayList<Integer> grades = new ArrayList<>();
    // Scanner object for reading user input from the console.
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentGradeTracker tracker = new StudentGradeTracker();
        tracker.runTracker(); // Start the main loop of the program
    }

    /**
     * Main control loop for the grade tracker application.
     */
    public void runTracker() {
        boolean running = true;
        System.out.println("--- Welcome to the Student Grade Tracker ---");

        while (running) {
            displayMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1:
                    addGrade();
                    break;
                case 2:
                    if (grades.isEmpty()) {
                        System.out.println("\n🚫 No grades entered yet. Please add grades first.");
                    } else {
                        displayStatistics();
                    }
                    break;
                case 3:
                    if (grades.isEmpty()) {
                        System.out.println("\n🚫 No grades entered yet. Please add grades first.");
                    } else {
                        generateSummaryReport();
                    }
                    break;
                case 4:
                    running = false;
                    System.out.println("\n✅ Exiting Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("\n⚠️ Invalid choice. Please enter a number between 1 and 4.");
            }
        }
        scanner.close(); // Close the scanner when the program exits
    }

    /**
     * Displays the main menu options to the user.
     */
    private void displayMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1. Add a Grade");
        System.out.println("2. Display Statistics (Lowest, Highest, Average)");
        System.out.println("3. Generate Full Summary Report");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    /**
     * Reads and validates the user's menu choice.
     * @return The integer value of the user's choice.
     */
    private int getMenuChoice() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.next(); // Consume the invalid input
            System.out.print("Enter your choice: ");
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character
        return choice;
    }

    /**
     * Prompts the user to enter a grade and adds it to the ArrayList.
     */
    private void addGrade() {
        System.out.print("Enter the grade (0-100): ");
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a whole number for the grade.");
            scanner.next(); // Consume the invalid input
            System.out.print("Enter the grade (0-100): ");
        }
        int grade = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        // Basic validation for typical grade range
        if (grade >= 0 && grade <= 100) {
            grades.add(grade);
            System.out.println("➕ Grade " + grade + " added successfully.");
        } else {
            System.out.println("❌ Grade must be between 0 and 100.");
        }
    }

    // ----------------- Calculation Methods -----------------

    /**
     * Calculates the average of all grades in the ArrayList.
     * @return The average grade as a double, or 0.0 if the list is empty.
     */
    private double calculateAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        // Use (double) for floating-point division
        return (double) sum / grades.size();
    }

    /**
     * Finds the lowest grade in the ArrayList using Collections.min().
     * @return The lowest grade as an int.
     */
    private int findLowestScore() {
        // Collections.min() finds the minimum element in the collection.
        return Collections.min(grades);
    }

    /**
     * Finds the highest grade in the ArrayList using Collections.max().
     * @return The highest grade as an int.
     */
    private int findHighestScore() {
        // Collections.max() finds the maximum element in the collection.
        return Collections.max(grades);
    }

    // ----------------- Display Methods -----------------

    /**
     * Calculates and displays the key statistics (Average, Lowest, Highest).
     */
    private void displayStatistics() {
        System.out.println("\n--- Grade Statistics ---");
        System.out.printf("⭐ Average Score: %.2f\n", calculateAverage());
        System.out.println("⬇️ Lowest Score:  " + findLowestScore());
        System.out.println("⬆️ Highest Score: " + findHighestScore());
    }

    /**
     * Generates and displays a complete summary report of all grades and statistics.
     */
    private void generateSummaryReport() {
        System.out.println("\n==================================");
        System.out.println("       STUDENT GRADE REPORT       ");
        System.out.println("==================================");

        // Display all entered grades
        System.out.println("\n📚 Grades Entered (" + grades.size() + " total):");
        for (int i = 0; i < grades.size(); i++) {
            // Print grades neatly in groups of 10
            System.out.printf("%5d", grades.get(i));
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        System.out.println(); // Newline after listing grades

        // Display the key statistics
        displayStatistics();

        System.out.println("\n==================================");
        System.out.println("      REPORT END OF GRADES        ");
        System.out.println("==================================");
    }
}