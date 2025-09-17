import java.util.Scanner;

public class CirclePerimeter {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		double area, radius, perimeter;
		System.out.println("Enter Radius:");
		radius = sc.nextDouble();
		area = 3.14 * radius * radius;
		perimeter = 2 * 3.14 * radius;
		System.out.println("Area=" + area + " perimeter=" + perimeter);
		sc.close();

	}

}
