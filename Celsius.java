import java.util.Scanner;

public class Celsius {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double cel, far;
		System.out.println("Enter the temperature in Celsius:");
		cel = sc.nextDouble();
		far = (cel * 1.8) + 32;
		System.out.println("Temperature in Farrenheit = " + far);
		sc.close();

	}

}
