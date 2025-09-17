
//read a number and print its factors.
import java.util.Scanner;

public class For9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i;
		System.out.println("Enter n:");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			if (n % i == 0) {
				System.out.println("The factors are: " + i);
			}
			sc.close();
		}
		

	}

}
