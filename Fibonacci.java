
//read a num and print fibonacci series of a number
import java.util.Scanner;

public class Fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int f1 = 0, f2 = 1, t, n, i;

		System.out.println("Enter how many fibo series you want:");
		n = sc.nextInt();

		for (i = 1; i <= n; i++) {
			System.out.print(f1 + " ");
			t = f1 + f2;
			f1 = f2;
			f2 = t;
			sc.close();
		}

	}

}
