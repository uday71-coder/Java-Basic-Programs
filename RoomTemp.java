import java.util.Scanner;

public class RoomTemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double temp;
		System.out.println("Enter the temperature ");
		temp = sc.nextDouble();
		System.out.println(temp + "°C");
		if (temp <= 20) {
			System.out.println("It is cold.");
		} else if (temp <= 30) {
			System.out.println("It is Normal.");
		} else {
			System.out.println("It is Hot.");
		}
		sc.close();

	}

}
