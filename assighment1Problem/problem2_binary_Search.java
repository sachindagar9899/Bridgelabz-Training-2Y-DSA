package assighment1Problem;

import java.util.*;

public class problem2_binary_Search {

    public static boolean binarySearch(String[] users, String target) {

        
        Arrays.sort(users);

        int left = 0;
        int right = users.length - 1;

       
        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (users[mid].equals(target)) {
                return true;
            } 
            else if (users[mid].compareTo(target) < 0) {
                left = mid + 1;
            } 
            else {
                right = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] users = new String[n];

        System.out.println("Enter usernames:");
        for (int i = 0; i < n; i++) {
            users[i] = sc.nextLine();
        }

        System.out.print("Enter username to search: ");
        String target = sc.nextLine();

        boolean result = binarySearch(users, target);

        System.out.println("Found: " + result);

        sc.close();
    }
}