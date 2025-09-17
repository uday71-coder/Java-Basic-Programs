
//1.Summation of numbers:print sum of 1 to n numbers.
import java.util.Scanner;

public class For7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i, sum = 0;
		System.out.println("Enter n value:");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			sum += i;
		}
		System.out.println("Sum = " + sum);
		sc.close();

	}

}
