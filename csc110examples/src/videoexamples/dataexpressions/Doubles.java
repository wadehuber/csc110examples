package videoexamples.dataexpressions;

public class Doubles {
	
		public static void main(String[] args) {
		double a = 13;
		double b = 13.0 * 17.0 /17.0;
		
		if (Math.abs(a - b) < 0.0001) {
			System.out.println("" + a + " == " + b);
		}
		else {
			System.out.println("" + a + " != " + b);
		}

	}

}
