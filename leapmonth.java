import java.util.Scanner;

public class leapmonth {


    public static void main(String[] args) {

        // Declare variables
        int year;
        int month;
        boolean isLeapMonth;

        try ( // Create Scanner object to read input from user
                Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the year: ");
            year = scanner.nextInt();
            
            System.out.print("Enter the month (1-12): ");
            month = scanner.nextInt();
            
            // Step 1: Check if year is divisible by 4
            isLeapMonth = (year % 4 == 0);
            
            // Step 2: AND must not be divisible by 100
            isLeapMonth = isLeapMonth && (month % 100 != 0);
            
            // Step 3: OR divisible by 400
            isLeapMonth = isLeapMonth || (month % 400 == 0);
            
            // Display result
            if (isLeapMonth) {
                System.out.println("Month " + month + " of year " + year + " is a LEAP MONTH.");
            } else {
                System.out.println("Month " + month + " of year " + year + " is NOT a leap month.");
            }
        }
    }
}
