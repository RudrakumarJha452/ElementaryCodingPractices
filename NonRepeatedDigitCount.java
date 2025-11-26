import java.util.*;

public class NonRepeatedDigitCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] freq = new int[10]; // for digits 0–9

        int temp = Math.abs(n); // handle negative numbers
        while (temp != 0) {
            int digit = temp % 10;
            freq[digit]++;
            temp /= 10;
        }

        int nonRepeatedCount = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] == 1) {
                nonRepeatedCount++;
            }
        }

        System.out.println("Count of non-repeated digits: " + nonRepeatedCount);
    }
}
