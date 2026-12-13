package Easy;
import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        int m=sc.nextInt();
        if(n<0){
            System.out.println("Not valid number");
        }
        else{
            for(int i=1;i<=n;i++){
                 System.out.println(m+"x"+i+"="+(m*i));
            }
           
        }
        
    }
    
}
