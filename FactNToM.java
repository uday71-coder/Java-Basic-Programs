
//Factors of n to m:
import java.util.Scanner;

public class FactNToM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, m,  i, j;
		System.out.println("Enter n: ");
		n = sc.nextInt();
		System.out.println("Enter m:");
		m = sc.nextInt();
		for (i = n; i <= m; i++) {
			
			System.out.println("Factors of " + i + " :");
			for (j = 1; j <= i; j++) {
				if (i % j == 0) {
					System.out.print(j + " ");
				}
			}
			System.out.println();
			sc.close();
		}

	}

}
