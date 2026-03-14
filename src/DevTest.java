import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("--- Testing getNonZeroLenString ---");
        String name = SafeInput.getNonZeroLenString(in, "Enter your name");
        System.out.println("You entered: " + name);

        System.out.println("\n--- Testing getInt ---");
        int anyInt = SafeInput.getInt(in, "Enter any integer");
        System.out.println("You entered: " + anyInt);

        System.out.println("\n--- Testing getDouble ---");
        double anyDouble = SafeInput.getDouble(in, "Enter any double");
        System.out.println("You entered: " + anyDouble);

        System.out.println("\n--- Testing getRangedInt ---");
        int rangedInt = SafeInput.getRangedInt(in, "Enter an integer", 1, 10);
        System.out.println("You entered: " + rangedInt);

        System.out.println("\n--- Testing getRangedDouble ---");
        double rangedDouble = SafeInput.getRangedDouble(in, "Enter a double", 1.5, 10.5);
        System.out.println("You entered: " + rangedDouble);

        System.out.println("\n--- Testing getYNConfirm ---");
        boolean confirm = SafeInput.getYNConfirm(in, "Do you like Java programming?");
        System.out.println("You entered: " + confirm);

        System.out.println("\n--- Testing getRegExString ---");
        // Testing with a simple 5-digit zip code pattern
        String zipCode = SafeInput.getRegExString(in, "Enter a 5-digit zip code", "^\\d{5}$");
        System.out.println("You entered: " + zipCode);

        System.out.println("\nAll tests complete!");
        in.close();
    }
}