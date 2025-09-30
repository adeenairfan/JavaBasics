package javaFlowControlLoops;

public class WhileLoop {
	
		public static void main(String[] args) {
		// Basic
		int count = 1;
		while (count <= 5) {
		System.out.println("Count: " + count);
		count++;
		}
		//with condition
		int number = 1234;
		int digits = 0;
		int temp = number;
		while (temp != 0) {
		temp /= 10;
		digits++;
		}
		System.out.println(number + " has " + digits + " digits");
}
}
