import java.util.Scanner;

public class PalindromePossible {
    public static boolean canFormPalindrome(String numStr) {
        // Frequency array for digits 0-9
        int[] freq = new int[10];
        for (char c : numStr.toCharArray()) {
            freq[c - '0']++;
        }

        // Count digits with odd frequency
        int oddCount = 0;
        for (int f : freq) {
            if (f % 2 != 0) {
                oddCount++;
            }
        }

        // Palindrome possible if at most one odd frequency
        return oddCount <= 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String numStr = sc.nextLine();  // Read as string to handle leading zeros too

        if (canFormPalindrome(numStr)) {
            System.out.println("Yes, digits can be rearranged to form a palindrome.");
        } else {
            System.out.println("No, digits cannot be rearranged to form a palindrome.");
        }

        sc.close();
    }
}