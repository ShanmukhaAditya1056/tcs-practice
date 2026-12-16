package Easy;
import java.util.Scanner;

public class hollowsphere {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String symbol = sc.next();

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(i==0 || i==n-1 || j==0 || j==n-1)
                    System.out.print(symbol);
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}