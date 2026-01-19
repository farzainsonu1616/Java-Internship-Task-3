import java.util.Scanner;

public class StudentResultSystem {

    // Method to validate marks
    static boolean isValidMarks(int marks) {
        return marks >= 0 && marks <= 100;
    }

    // Method to calculate grade
    static char calculateGrade(double percentage) {
        char grade;

        if (percentage >= 90) grade = 'A';
        else if (percentage >= 75) grade = 'B';
        else if (percentage >= 60) grade = 'C';
        else if (percentage >= 40) grade = 'D';
        else grade = 'F';

        return grade;
    }

    // Method to display result
    static void displayResult(String name, int total, double percentage, char grade) {
        System.out.println("\n----- RESULT -----");
        System.out.println("Student Name : " + name);
        System.out.println("Total Marks  : " + total);
        System.out.println("Percentage   : " + percentage + "%");

        switch (grade) {
            case 'A':
                System.out.println("Grade        : A (Excellent)");
                break;
            case 'B':
                System.out.println("Grade        : B (Very Good)");
                break;
            case 'C':
                System.out.println("Grade        : C (Good)");
                break;
            case 'D':
                System.out.println("Grade        : D (Pass)");
                break;
            default:
                System.out.println("Grade        : F (Fail)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("\nEnter Student Name: ");
            String name = sc.next();

            int totalMarks = 0;
            int subjects = 5;

            for (int i = 1; i <= subjects; i++) {
                System.out.print("Enter marks for subject " + i + ": ");
                int marks = sc.nextInt();

                if (!isValidMarks(marks)) {
                    System.out.println("Invalid marks! Enter between 0 to 100.");
                    i--;        // repeat the same subject
                    continue;   // skip invalid input
                }
                totalMarks += marks;
            }

            double percentage = totalMarks / (double) subjects;
            char grade = calculateGrade(percentage);

            displayResult(name, totalMarks, percentage, grade);

            System.out.print("\nDo you want to enter another student? (yes/no): ");
            String choice = sc.next();

            if (choice.equalsIgnoreCase("no")) {
                break; // exit loop
            }
        }

        sc.close();
        System.out.println("\nProgram Ended.");
    }
}
