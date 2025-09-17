import java.util.Scanner;

public class Greet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name;
		System.out.println("Enter the name: ");
		name = sc.nextLine();
		
		System.out.println("Hello " + name + "! Welcome to Java.");
		sc.close();

	}

}
