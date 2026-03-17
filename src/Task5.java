import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        String noSpaces = input.replaceAll("\\s+", "");
        
        System.out.println("String without spaces: " + noSpaces);
        scanner.close();
    }
}
