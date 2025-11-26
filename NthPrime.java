import java.util.*;
public class NthPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int count = 0, num = 2;

        while (true) {
            if (isPrime(num)) {
                count++;
                if (count == n) {
                    System.out.println(n + "th prime number is " + num);
                    break;
                }
            }
            num++;
        }
    }

    static boolean isPrime(int x) {
        if (x < 2) return false;
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) return false;
        }
        return true;
    }
}