
// print n to m values
import java.util.Scanner;

public class For3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, m;
		System.out.println("Enter n value:");
		n = sc.nextInt();
		System.out.println("Enter m value:");
		m = sc.nextInt();
		for (int i = n; i <= m; i++) {
			System.out.print(i + " ");
		}
		sc.close();

	}

}
