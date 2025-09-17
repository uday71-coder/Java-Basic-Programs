import java.util.Scanner;

public class LogicOprt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double a, b, c;
		System.out.println("Enter the value of a:");
		a = sc.nextDouble();
		System.out.println("Enter the value of b:");
		b = sc.nextDouble();
		System.out.println("Enter the value of c:");
		c = sc.nextDouble();
		if (a > b && a > c) {
			System.out.println("Biggest = " + a);
		} else if (b > c) {
			System.out.println("Biggest = " + b);
		} else {
			System.out.println("Biggest = " + c);

		}
		sc.close();

	}

}
