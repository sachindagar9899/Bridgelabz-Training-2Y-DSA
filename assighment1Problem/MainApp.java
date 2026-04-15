package assighment1Problem;

import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ===== Problem 1 =====
        System.out.print("Enter number of temperatures: ");
        int n = sc.nextInt();

        int[] temp = new int[n];

        System.out.println("Enter temperatures:");
        for (int i = 0; i < n; i++) {
            temp[i] = sc.nextInt();
        }

        System.out.println("Average: " + AverageTemp_Algorithm1.averageA(temp));

        // ===== Problem 2 (Binary + Hash in ONE class) =====
        sc.nextLine();

        System.out.print("\nEnter number of users: ");
        int m = sc.nextInt();
        sc.nextLine();

        String[] users = new String[m];

        System.out.println("Enter usernames:");
        for (int i = 0; i < m; i++) {
            users[i] = sc.nextLine();
        }

        System.out.print("Enter username to search: ");
        String target = sc.nextLine();

        System.out.println("Binary: " +
         
                  problem2_binary_Search.binarySearch(users, target));

        System.out.println("Hash: " +
            problem2_binaryAndhashSearch.hashSearch(users, target));

        // ===== Problem 3 =====
        System.out.print("\nEnter completed courses count: ");
        int c = sc.nextInt();

        int[] completed = new int[c];
        System.out.println("Enter completed courses:");
        for (int i = 0; i < c; i++) {
            completed[i] = sc.nextInt();
        }

        System.out.print("Enter prerequisites count: ");
        int p = sc.nextInt();

        int[] prereq = new int[p];
        System.out.println("Enter prerequisites:");
        for (int i = 0; i < p; i++) {
            prereq[i] = sc.nextInt();
        }

        System.out.println("Check A: " +
            Problem3_Prerequisite.checkA(completed, prereq));

        System.out.println("Check B: " +
            Problem3_Prerequisite.checkB(completed, prereq));

        // ===== Problem 4 =====
        System.out.print("\nEnter array size for sorting: ");
        int s = sc.nextInt();

        int[] arr = new int[s];
        System.out.println("Enter elements:");

        for (int i = 0; i < s; i++) {
            arr[i] = sc.nextInt();
        }

        int[] arr2 = arr.clone();
        int[] arr3 = arr.clone();

        Problem4_Sorting.bubbleSort(arr);
        System.out.println("Bubble: " + Arrays.toString(arr));

        Problem4_Sorting.insertionSort(arr2);
        System.out.println("Insertion: " + Arrays.toString(arr2));

        Problem4_Sorting.mergeSort(arr3, 0, arr3.length - 1);
        System.out.println("Merge: " + Arrays.toString(arr3));

        sc.close();
    }
}