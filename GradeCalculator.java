import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {
        // Create a Scanner object to read input from the user.
        Scanner scanner = new Scanner(System.in);

        System.out.println("------------------------------------");
        System.out.println("      Student Grade Calculator      ");
        System.out.println("------------------------------------");

        // 1. Get the number of subjects from the user.
        System.out.print("Enter the total number of subjects: ");
        int numSubjects = scanner.nextInt();

        // Create an array to store the marks for each subject.
        int[] marks = new int[numSubjects];
        int totalMarks = 0;

        // 2. Get the marks for each subject from the user.
        System.out.println("\nEnter the marks obtained in each subject (out of 100):");
        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
            
            // Validate input: marks should be between 0 and 100.
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks. Please enter a value between 0 and 100.");
                System.out.print("Enter marks for Subject " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();
            }
            
            // Add the current subject's marks to the total.
            totalMarks += marks[i];
        }

        // 3. Calculate the average percentage.
        // We cast totalMarks to double to ensure the division results in a decimal value.
        double averagePercentage = (double) totalMarks / numSubjects;

        // 4. Determine the grade based on the average percentage.
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F'; // Fail
        }

        // 5. Display the results to the user.
        System.out.println("\n---------- RESULTS ----------");
        System.out.println("Total Marks Obtained: " + totalMarks + " out of " + (numSubjects * 100));
        // Use printf for formatted output to show two decimal places.
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Final Grade: " + grade);
        System.out.println("---------------------------");

        // Close the scanner to prevent resource leaks.
        scanner.close();
    }
}