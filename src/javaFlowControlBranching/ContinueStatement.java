package javaFlowControlBranching;

public class ContinueStatement {
	
	public static void main(String[] args) {
		// Skipping iteration
		for (int i = 1; i <= 5; i++) {
		if (i == 3) {
		continue;
		}
		System.out.println(i);
		}
		// Printing odd numbers

		for (int i = 1; i <= 10; i++) {
		if (i % 2 == 0) {
		continue;
		}
		System.out.print(i + " ");
		}
		}

}
