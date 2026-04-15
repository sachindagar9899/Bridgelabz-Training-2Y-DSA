package assighment1Problem;

import java.util.HashSet;

public class Problem3_Prerequisite {

    public static boolean checkA(int[] completed, int[] prereq) {

        
        if (prereq.length == 0) return true;

        for (int i = 0; i < prereq.length; i++) {
            boolean found = false;

            for (int j = 0; j < completed.length; j++) {
                if (prereq[i] == completed[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return false;
            }
        }

        return true;
    }

 
    public static boolean checkB(int[] completed, int[] prereq) {

        HashSet<Integer> set = new HashSet<>();

     
        for (int c : completed) {
            set.add(c);
        }

        for (int p : prereq) {
            if (!set.contains(p)) {
                return false;
            }
        }

        return true;
    }

    
    public static void main(String[] args) {

        int[] completed = {1, 2, 3, 4};
        int[] prereq = {2, 3};

        System.out.println("Using Nested Loop (A): " + checkA(completed, prereq));
        System.out.println("Using HashSet (B): " + checkB(completed, prereq));
    }
}