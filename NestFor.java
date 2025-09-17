
//read n numbers and print theire factors.
import java.util.Scanner;

public class NestFor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, x, i, j;
		System.out.println("Enter how many numbers you want to input: ");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			System.out.println("Enter Number: ");
			x = sc.nextInt();
			for (j = 1; j <= x; j++) {
				if (x % j == 0) {
					System.out.print(j + " ");
				}
			}
			System.out.println();
		}

	}

}
