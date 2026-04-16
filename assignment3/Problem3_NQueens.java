package assignment3;

public class Problem3_NQueens {

    static int N = 4; 

    static boolean isSafe(int[] board, int row, int col) {

        for (int i = 0; i < row; i++) {
            int prevCol = board[i];

          
            if (prevCol == col || Math.abs(prevCol - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    static boolean solve(int[] board, int row) {

      
        if (row == N) return true;

        for (int col = 0; col < N; col++) {

            if (isSafe(board, row, col)) {

                board[row] = col;

                if (solve(board, row + 1)) return true;

               
                board[row] = -1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
    	int[] board = new int[N];

   
    	for (int i = 0; i < N; i++) {
    	    board[i] = -1;
    	}

    	if (solve(board, 0)) {

    	    System.out.println("Solution Found:");

    	    for (int i = 0; i < N; i++) {
    	        for (int j = 0; j < N; j++) {
    	            if (board[i] == j)
    	                System.out.print("Q ");
    	            else
    	                System.out.print(". ");
    	        }
    	        System.out.println();
    	    }

    	} else {
    	    System.out.println("No Solution");
    	}

    }
}