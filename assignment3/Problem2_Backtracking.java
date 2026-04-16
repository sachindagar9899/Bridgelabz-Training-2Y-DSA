package assignment3;

public class Problem2_Backtracking {

    static int[][] directions = {
        {-1, -1}, {-1, 0}, {-1, 1},
        {0, -1},          {0, 1},
        {1, -1},  {1, 0}, {1, 1}
    };

    static boolean dfs(char[][] grid, String word, int i, int j, int index, boolean[][] visited) {

     
        if (index == word.length()) return true;

       
        if (i < 0 || j < 0 || i >= 4 || j >= 4 ||
            visited[i][j] || grid[i][j] != word.charAt(index)) {
            return false;
        }

        visited[i][j] = true;

      
        for (int[] d : directions) {
            if (dfs(grid, word, i + d[0], j + d[1], index + 1, visited)) {
                return true;
            }
        }

       
        visited[i][j] = false;

        return false;
    }

    public static void main(String[] args) {
    	char[][] grid = {
    		    {'C','A','T','S'},
    		    {'O','R','E','A'},
    		    {'D','E','A','M'},
    		    {'E','L','L','S'}
    		};

    		String word = "DREAM";

    		boolean found = false;
    		boolean[][] visited = new boolean[4][4];

    		
    		for (int i = 0; i < 4; i++) {
    		    for (int j = 0; j < 4; j++) {
    		        if (dfs(grid, word, i, j, 0, visited)) {
    		            found = true;
    		            break;
    		        }
    		    }
    		}

    		System.out.println("Word Found: " + found);

    }
}