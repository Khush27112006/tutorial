import java.util.Scanner;

class InitCauseExample {

    // Method demonstrating exception chaining using initCause()
    static void convertToNumber(String input) throws Exception {
        try {
            int number = Integer.parseInt(input); // May cause NumberFormatException
            System.out.println("Converted number: " + number);
        } catch (NumberFormatException e) {
            // Create a new exception
            Exception ex = new Exception("Conversion failed: Invalid numeric input");
            
            // Set the original exception as the cause
            ex.initCause(e);
            
            // Throw the chained exception
            throw ex;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a value: ");
        String input = sc.next();

      try {
            convertToNumber(input);
        } catch (Exception e) {
            // Display main exception message
            System.out.println("Main Exception: " + e.getMessage());

            // Display original cause
            System.out.println("Original Cause: " + e.getCause());
        }

        sc.close();
    }
}



