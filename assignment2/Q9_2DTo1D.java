package assignment2;
import java.util.*;

public class Q9_2DTo1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] arr = new int[r][c];
        int[] oneD = new int[r * c];

        int index = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
                oneD[index++] = arr[i][j];
            }
        }

        for (int num : oneD) {
            System.out.print(num + " ");
        }
    }
}