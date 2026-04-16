package assignment2;
import java.util.*;

public class Q18_ArrayIndex {

    static void generate(int[] arr) {
        System.out.println(arr[100]);
    }

    static void handle(int[] arr) {
        try {
            System.out.println(arr[100]);
        } catch (Exception e) {
            System.out.println("Handled ArrayIndexOutOfBounds");
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};

        // generate(arr);
        handle(arr);
    }
}