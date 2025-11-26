import java.util.*;

public class UniqueCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] freq = new int[10]; // for digits 0–9

        while (n != 0) {
            int digit = n % 10;
            freq[digit]++;
            n /= 10;
        }

        int uniqueCount = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] == 1) {
                uniqueCount++;
            }
        }

        System.out.println("Unique digit count: " + uniqueCount);
    }
}