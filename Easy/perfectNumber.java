package Easy;
import java.util.Scanner;

public class perfectNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        sc.close();
        long sum=0;
        for(int i=0;i<=n/2;i++){
            if(n%i==0)
                sum+=i;
        
        System.out.println(n> 1 && n == sum ? "perfect" : "not perfect");
        }}

}
    

