import java.util.Scanner;

public class SecHour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sec;
		double hours;
		System.out.println("Enter Seconds:");
		sec = sc.nextInt();
		hours = sec / 3600.0;
		System.out.println("Converted Seconds = " + hours + " hours");
		sc.close();

	}

}
