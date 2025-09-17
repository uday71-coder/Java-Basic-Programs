
//read a number and print it is armstrong number or not.
import java.util.Scanner;

public class ArmstrongNum {

	public static void main(String[] args) {
		// TODO Auto-generated method
		int n, m, ld, count = 0;
		double sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n: ");
		n = sc.nextInt();
		m = n;
		// count no.of digits
		while (n > 0) {
			count++;
			n = n / 10;
		}
		System.out.println("Count = " + count);
		n = m;
		while (n > 0) {
			ld = n % 10;
			sum += Math.pow(ld, count);
			n = n / 10;

		}
		System.out.println("Sum = " + sum);
		if (sum == m) {
			System.out.println("It is a Armstrong Number : " + m);
		} else {
			System.out.println("Not a Armstrong Number : " + m);
		}
		sc.close();

	}

}
