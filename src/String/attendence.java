package String;


import java.util.Scanner;

public class attendence {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input required criteria, present days, and total days
        System.out.print("Enter required attendance percentage: ");
        double requiredPercentage = scanner.nextDouble();

        System.out.print("Enter number of days attended: ");
        double presentDays = scanner.nextDouble();

        System.out.print("Enter total number of days: ");
        double totalDays = scanner.nextDouble();

        // Calculate current percentage
        double currentPercentage = (presentDays / totalDays) * 100;

        System.out.printf("\nCurrent Attendance: %.2f%%\n", currentPercentage);

        // Check if attendance is already sufficient
        if (currentPercentage >= requiredPercentage) {
            System.out.println("Attendance criteria already fulfilled.");
        } else {
            // Calculate additional days required
            int additionalDays = 0;
            while (((presentDays + additionalDays) / (totalDays + additionalDays)) * 100 < requiredPercentage) {
                additionalDays++;
            }
            System.out.println("Additional days required to meet attendance criteria: " + additionalDays);
        }

        scanner.close();
    }
}

