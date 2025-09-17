
//read n numbers and print their sum and average.
import java.util.Scanner;

public class SumAvg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, x, i, sum = 0;
		double avg;
		System.out.println("Enter how many numbers you want to input: ");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			System.out.println("Enter the number: ");
			x = sc.nextInt();
			sum += x;

		}
		avg = sum / (double) n;
		sc.close();
		System.out.println("Sum = " + sum + " Avg = " + avg);

	}

}
