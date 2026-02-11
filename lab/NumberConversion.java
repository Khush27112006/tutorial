import java.util.Scanner;

class NumberConversion {

    // Method that attempts to convert String to Integer and chains the exception
    static void convertToNumber(String input) throws RuntimeException {
        try {
            int number = Integer.parseInt(input); // Causes NumberFormatException
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            // Wrapping the original exception inside RuntimeException
            throw new RuntimeException("Invalid input! Unable to convert string to integer.", e);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input that cannot be converted to integer
        System.out.print("Enter a value: ");
        String input = sc.next();

        try {
            convertToNumber(input);
        } catch (RuntimeException e) {
            // Display main exception message
            System.out.println("Main Exception: " + e.getMessage());

            // Display original cause
            System.out.println("Original Cause: " + e.getCause());
        }

        sc.close();
    }
    }

