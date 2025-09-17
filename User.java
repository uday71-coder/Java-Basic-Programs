import java.util.Scanner;

public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String uname;
		int password;
		System.out.println("Enter Username: ");
		uname = sc.nextLine();
		System.out.println("Enter Password: ");
		password = sc.nextInt();
		if (uname.equals("admin") && password == 1234) {
			System.out.println("Login Sucessfull!");
		} else {
			System.out.println("Invalid Login!");
		}
		sc.close();

	}

}
