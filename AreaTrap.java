import java.util.Scanner;

public class AreaTrap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double a, b, height, areaOfTrapezium;
		System.out.println("Enter the length of a:");
		a = sc.nextDouble();
		System.out.println("Enter the length of b:");
		b = sc.nextDouble();
		System.out.println("Enter height:");
		height = sc.nextDouble();
		areaOfTrapezium = (0.5) * (a + b) * height;
		System.out.println("Area Of Trapezium = " + areaOfTrapezium);
		sc.close();

	}

}
