package assignment2;
import java.util.*;

public class Q12_Substring {

    static String mySubstring(String s, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += s.charAt(i);
        }
        return result;
    }

    static boolean compare(String a, String b) {
        return a.equals(b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        int start = sc.nextInt();
        int end = sc.nextInt();

        String s1 = mySubstring(text, start, end);
        String s2 = text.substring(start, end);

        System.out.println("Custom: " + s1);
        System.out.println("Built-in: " + s2);
        System.out.println("Equal: " + compare(s1, s2));
    }
}