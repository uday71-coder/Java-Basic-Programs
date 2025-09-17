
//read n numbers and print biggest.
import java.util.Scanner;

public class Biggest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, x, i, big;
		System.out.println("Enter how many numbers you want to print: ");
		n = sc.nextInt();
		System.out.println("Enter the first number:");
		big = sc.nextInt();
		for (i = 1; i < n; i++) {
			System.out.println("Enter the number: ");
			x = sc.nextInt();
			if (x > big) {
				big = x;
			}
			
		}
		System.out.println("Biggest Number = " + big);
		sc.close();

	}

}
