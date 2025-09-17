import java.util.Scanner;

public class Email {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String firstName, lastName;
		System.out.println("Enter the Firstname:");
		firstName = sc.nextLine();
		System.out.println("Enter the Lastname:");
		lastName = sc.nextLine();
		System.out.println(firstName + "." + lastName + "@gmail.com");
		sc.close();

	}

}
