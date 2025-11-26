import java.util.*;


public class Multiple {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        if(n%m==0){
            System.out.println(n+" is exact multiple of "+m);
        }
        else{
            System.out.println(n+" is not exact multiple of "+m);
        }
    }
}
