package assighment1Problem;

import java.util.*;

public class problem2_binaryAndhashSearch {
	public static void main(String [] args) {
   	 Scanner sc = new Scanner(System.in);
   	 int n = sc.nextInt();
        sc.nextLine(); 

        String[] users = new String[n];
        String target = sc.next();

        System.out.println("Enter usernames:");

        for (int i = 0; i < n; i++) {
            users[i] = sc.nextLine();
        }
   

        int left = 0, right = users.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (users[mid].equals(target)) {
                System.out.println("true"); 
            } else if (users[mid].compareTo(target) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("false"); 
    }

    
    public static boolean hashSearch(String[] users, String target) {
        HashSet<String> set = new HashSet<>();

        for (String user : users) {
            set.add(user);
        }

        return set.contains(target);
    }
}