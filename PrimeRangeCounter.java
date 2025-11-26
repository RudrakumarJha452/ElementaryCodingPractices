import java.util.*;

public class PrimeRangeCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int L = sc.nextInt(); // lower bound
        int R = sc.nextInt(); // upper bound

        int count = 0;
        for (int i = L; i <= R; i++) {
            if (isPrime(i)) {
                count++;
            }
        }

        System.out.println("Number of primes between " + L + " and " + R + " is: " + count);
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}