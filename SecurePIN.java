import java.util.Scanner;

public class SecurePIN {
    public static String generatePIN(int alpha, int beta, int gamma) {

        int d1 = alpha % 10;
        int d2 = beta % 10;
        int d3 = gamma % 10;
        int d4 = (alpha + beta + gamma) % 10;


        return "" + d1 + d2 + d3 + d4;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Alpha: ");
        int alpha = sc.nextInt();

        System.out.print("Enter Beta: ");
        int beta = sc.nextInt();

        System.out.print("Enter Gamma: ");
        int gamma = sc.nextInt();

        String pin = generatePIN(alpha, beta, gamma);
        System.out.println("Generated Secure PIN: " + pin);

        sc.close();
    }
}