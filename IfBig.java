import java.util.Scanner;

public class IfBig {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a, b;
		System.out.println("Enter the value of a:");
		a = sc.nextInt();
		System.out.println("Enter the value of b:");
		b = sc.nextInt();
		if (a > b) {
			System.out.println("a is bigger.");
		}
		if (a < b) {
			System.out.println("b is bigger.");
		}
		if (a == b) {
			System.out.println(a + "=" + b + "(is equal)");
		}
		sc.close();

	}

}
