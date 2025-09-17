import java.util.Scanner;

public class CalcMenu {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double a, b, res;
		int choice;
		System.out.println("CALCULATOR");
		System.out.println("-".repeat(20));
		System.out.println("1.Add\n2.Sub\n3.Mult\n4.Div\nEnter Choice:");
		choice = sc.nextInt();
		System.out.println("Enter num1:");
		a = sc.nextDouble();
		System.out.println("Enter num2:");
		b = sc.nextDouble();
		if (choice == 1) {
			res = a + b;
			System.out.println("Add= " + res);
		} else if (choice == 2) {
			res = a - b;
			System.out.println("Sub= " + res);
		} else if (choice == 3) {
			res = a * b;
			System.out.println("Mult= " + res);
		} else if (choice == 4) {
			res = a / b;
			System.out.println("Div= " + res);
		} else if (choice == 5) {
			System.out.println("Invalid choice.");
		}
		sc.close();

	}

}
