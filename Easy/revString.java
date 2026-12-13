import java.util.Scanner;

public class revString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String S=sc.nextLine();
        System.out.println("Reversed String : "+new StringBuilder(S).reverse());
        
    }
    
}
