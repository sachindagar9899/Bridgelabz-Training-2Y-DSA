package assighment1Problem;

public class AverageTemp_Algorithm1 {
	

	    public static double averageA(int[] temperature) {
	        int total = 0;

	        for (int i = 0; i < temperature.length; i++) {
	            total += temperature[i];
	        }

	        return (double) total / temperature.length;
	    }

	    public static void main(String[] args) {
	        int[] temp = {20, 25, 22, 24, 21};

	        System.out.println("Average (Algorithm A): " + averageA(temp));
	    }
	

}
