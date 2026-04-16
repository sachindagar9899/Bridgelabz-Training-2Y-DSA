package assignment2;
import java.util.*;

public class Q17_NumberFormat {

    static void generate(String s) {
        int num = Integer.parseInt(s);
        System.out.println(num);
    }

    static void handle(String s) {
        try {
            int num = Integer.parseInt(s);
            System.out.println(num);
        } catch (Exception e) {
            System.out.println("Handled NumberFormatException");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();


        handle(s);
    }
}