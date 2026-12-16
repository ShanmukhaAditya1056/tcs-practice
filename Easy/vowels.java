package Easy;
import java.util.Scanner;

public class vowels {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
       String s=sc.nextLine().toLowerCase();
       int vowels =s.replaceAll("[^aeiou]","").length();
       int consonents=s.replaceAll("[^b-df-hj-np-tv-z]","").length();
       System.out.println("no of vowels :"+vowels);
       System.out.println("no of consonents: "+consonents);
    }
    
}
 