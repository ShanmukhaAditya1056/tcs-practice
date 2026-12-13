package Easy;

import java.util.Scanner;
public class equalStrings {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String s1 = sc.nextLine();
            String s2 = sc.nextLine();
            if (s1.equals(s2)) {
                System.out.println("username vaild");
            } else {
                System.out.println("username not valid");
            }
        }
    }
}
