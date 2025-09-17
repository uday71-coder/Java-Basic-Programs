import java.util.Scanner;

public class Areas {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double base, height, length, width, radius, areaOfTri, areaOfRec, areaOfCir;
		int choice;
		System.out.println("Areas.");
		System.out.println("_".repeat(10));
		System.out.println("1.Area Of Tiangle\n2.Area Of Rectangle.\n3.Area Of Circle.\nEnter Choice:");
		choice = sc.nextInt();

		if (choice == 1) {
			System.out.println("Enter Base:");
			base = sc.nextDouble();
			System.out.println("Enter Height:");
			height = sc.nextDouble();
			areaOfTri = 0.5 * base * height;
			System.out.println("Area Of Triangle = " + areaOfTri);
		}

		else if (choice == 2) {
			System.out.println("Enter Length:");
			length = sc.nextDouble();
			System.out.println("Enter Width:");
			width = sc.nextDouble();
			areaOfRec = length * width;
			System.out.println("Area Of Rectangle = " + areaOfRec);
		}

		else if (choice == 3) {
			System.out.println("Enter Radius:");
			radius = sc.nextDouble();
			areaOfCir = 3.14 * radius * radius;
			System.out.println("Area Of Circle = " + areaOfCir);
		} else {
			System.out.println("Invalid Choice.");
		}
		sc.close();
	}

}
