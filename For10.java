
//read a num and print no.of factors
import java.util.Scanner;

public class For10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i, sum = 0;
		System.out.println("Enter n value:");
		n = sc.nextInt();
		for (i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		System.out.println("Sum of factors: " + sum);
		if (sum == n) {
			System.out.println("Perfect number" + n);
		} else {
			System.out.println("Not perfect number" + n);
		}

		sc.close();

	}

}
