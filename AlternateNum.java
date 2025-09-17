
//print 1 0 1 0 1 0 1 0.....n
import java.util.Scanner;

public class AlternateNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int i, n;
		System.out.println("Enter n:");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			System.out.print(i % 2 + " ");
			sc.close();
		}

	}

}
