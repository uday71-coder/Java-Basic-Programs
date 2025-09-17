
//calculate 1/x^1-1/x^2+3/x^3.....+-n/x^n
import java.util.Scanner;

public class Series {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int i, n, sign = 1;
		double x, sum = 0.0;
		System.out.println("Enter n value:");
		n = sc.nextInt();
		System.out.println("Enter x value:");
		x = sc.nextDouble();
		for (i = 1; i <= n; i++) {
			sum += (i / Math.pow(x, i)) * sign;
			sign *= -1;
			sc.close();
		}
		System.out.println("Sum = " + sum);
		System.out.printf("sum=%.2f", sum);
		

	}

}
