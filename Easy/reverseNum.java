package Easy;
import java.util.Scanner;
public class reverseNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long result=0;
        while(n!=0) {
             result=result*10+ n%10;
             n/=10;
        }
        System.out.println(result );
    }
}
