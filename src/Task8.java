import java.util.Scanner;
import java.util.Arrays;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the first string: ");
        String str1 = scanner.nextLine();
        
        System.out.print("Enter the second string: ");
        String str2 = scanner.nextLine();
        
        String cleanStr1 = str1.replaceAll("\\s+", "").toLowerCase();
        String cleanStr2 = str2.replaceAll("\\s+", "").toLowerCase();
        
        if (cleanStr1.length() != cleanStr2.length()) {
            System.out.println("The strings are not anagrams.");
        } else {
            char[] charArray1 = cleanStr1.toCharArray();
            char[] charArray2 = cleanStr2.toCharArray();
            
            Arrays.sort(charArray1);
            Arrays.sort(charArray2);
            
            if (Arrays.equals(charArray1, charArray2)) {
                System.out.println("The strings are anagrams.");
            } else {
                System.out.println("The strings are not anagrams.");
            }
        }
        
        scanner.close();
    }
}
