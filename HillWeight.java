import java.util.Scanner;

public class HillWeight {
    public static int calculateWeight(int height) {
        int weight = 0;


        for (int row = 1; row <= height; row++) {
            int start = row;
            int mid = row * 2 - 1; // number of elements in row


            for (int i = 0; i < row; i++) {
                weight += (start + i);
            }


            for (int i = row - 2; i >= 0; i--) {
                weight += (start + i);
            }
        }

        return weight;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height of hill: ");
        int height = sc.nextInt();

        int weight = calculateWeight(height);
        System.out.println("Weight of hill pattern = " + weight);

        sc.close();
    }
}