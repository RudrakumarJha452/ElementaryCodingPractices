import java.util.*;
public class OddEvenCounter {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int[] arr=new int[5];
        int odd=0;
        int even=0;
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
            if(arr[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("There are "+even+" even numbers");
        System.out.println(("There are "+odd+" odd numbers"));
    }
}
