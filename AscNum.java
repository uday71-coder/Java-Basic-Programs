import java.util.Scanner; //read nums and print in ascending order.

public class AscNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a, b;
		System.out.println("enter first number:");
		a = sc.nextInt();
		System.out.println("enter second number:");
		b = sc.nextInt();
		if (a < b) {
			System.out.println(a + "," + b);
		} else {
			System.out.println(b + "," + a);
		}
		sc.close();

	}

}
