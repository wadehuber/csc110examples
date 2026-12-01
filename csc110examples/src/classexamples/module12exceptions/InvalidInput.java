package classexamples.module12exceptions;

import java.util.Scanner;

public class InvalidInput {

	public static void main(String args[]) {
		Scanner keyboard = new Scanner(System.in);

		int number;

		while (true) {
		    System.out.print("Enter an integer: ");

		    try {
		        number = Integer.parseInt(
		            keyboard.nextLine()
		        );
		        break;
		    }
		    catch (NumberFormatException e) {
		        System.out.println(
		            "Invalid integer. Try again."
		        );
		    }
		}

		System.out.println("You entered " + number);

	}


}
