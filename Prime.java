
//read a num and print no.of factors
import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i;
		boolean prime = true;// n is prime is my assumption
		System.out.println("Enter n value:");
		n = sc.nextInt();
		for (i = 2; i <= n / 2; i++) {
			if (n % i == 0) { // not a prime number
				prime = false;
				break;

			}

		}
		System.out.println("Prime Number : " + prime);
		if (prime) {
			System.out.println("Prime Number: " + n);
		} else {
			System.out.println(" Not Prime Number: " + n);
		}

		sc.close();

	}

}
