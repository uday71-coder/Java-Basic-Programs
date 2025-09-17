import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double base, height, area;
		System.out.println("Enter the value of Base:");
		base = sc.nextDouble();
		System.out.println("Enter the value for height:");
		height = sc.nextDouble();
		area = 0.5 * base * height;
		System.out.println("Area Of Triangle=" + area);
		sc.close();

	}

}
