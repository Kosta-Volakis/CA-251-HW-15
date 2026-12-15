import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
				 Rational first = Rational.fromString(s.next());
	                String operation = s.next();
	                Rational second = Rational.fromString(s.next());
	                Rational answer;

	                switch (operation) {
	                case "+":
	                    answer = first.add(second);
	                    break;
	                case "-":
	                    answer = first.add(second.neg());
	                    break;
	                case "*":
	                    answer = first.mul(second);
	                    break;
	                case "/":
	                    answer = first.mul(second.inv());
	                    break;
	                default:
	                    throw new IllegalArgumentException("Unknown operation: " + operation);
	                }

	                System.out.println("result is " + answer);
	            }
	        }
	    }
	}