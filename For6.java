
//read a num and print its multiplication table
import java.util.Scanner;

public class For6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i;
		System.out.println("Enter n:");
		n = sc.nextInt();
		for (i = 1; i <= 10; i++) {

			System.out.println(n + " x " + i + " = " + (n * i));
		}
		sc.close();

	}

}
