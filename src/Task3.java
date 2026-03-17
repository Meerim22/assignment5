import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        String cleanInput = input.replaceAll("\\s+", "").toLowerCase();
        
        StringBuilder reversed = new StringBuilder(cleanInput);
        reversed.reverse();
        
        if (cleanInput.equals(reversed.toString())) {
            System.out.println("The string is a palindrome.");
        } else {
            System.out.println("The string is not a palindrome.");
        }
        
        scanner.close();
    }
}
