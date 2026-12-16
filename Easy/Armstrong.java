package Easy;
import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        String s=Integer.toString(n);
        long sum=0;
        for(char c:s.toCharArray())
            sum+=(long)Math.pow(c-'0',s.length());
        System.out.println(n==sum ? "Armstrong": "Not Armstrong");
    }
}

