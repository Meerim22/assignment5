import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        if (input.isEmpty()) {
            System.out.println("String is empty.");
            scanner.close();
            return;
        }

        Map<Character, Integer> charCounts = new HashMap<>();
        for (char c : input.toCharArray()) {
            if (c != ' ') { // Ignoring spaces just in case makes more sense
                charCounts.put(c, charCounts.getOrDefault(c, 0) + 1);
            }
        }
        
        char mostFrequent = ' ';
        int maxCount = 0;
        
        for (Map.Entry<Character, Integer> entry : charCounts.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        
        if (maxCount > 0) {
            System.out.println("Most frequent character is '" + mostFrequent + "' with " + maxCount + " occurrences.");
        } else {
            System.out.println("No visible characters to count.");
        }
        
        scanner.close();
    }
}
