package PRACTICE;

public class Typecasting {
	 public static void main(String[] args) {
	        int a = 10;
	        double b = a;          // Widening casting
	        double x = 9.7;
	        int y = (int) x;       // Narrowing casting

	        System.out.println("Widening: int to double = " + b);
	        System.out.println("Narrowing: double to int = " + y);
	    }

}
