import java.util.Scanner;

public class ForName {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name;
		System.out.println("Enter name:");
		name = sc.nextLine();
		for (int i = 1; i <= 10; i++) {
			System.out.println(name);
		}
		sc.close();

	}

}
