
//read n numbers and print prime numbers or not.
import java.util.Scanner;

public class NestForPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int i, n, j, x;
		System.out.println("Enter how many numbers you want to print: ");
		n = sc.nextInt();

		for (i = 1; i <= n; i++) {
			System.out.println("Enter Number: ");
			x = sc.nextInt();
			boolean prime = true;
			for (j = 2; j <= x / 2; j++) {
				if (x % j == 0) {
					prime = false;
					break;

				}
			}
			if (prime == true) {
				System.out.println("Prime Number: " + x);
				
			} else {
				System.out.println("Not a prime Number: " + x);
			}
			System.out.println();

		}
		sc.close();

	}

}
