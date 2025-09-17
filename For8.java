
//print odd numbers between 1 to n.
import java.util.Scanner;

public class For8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, i;
		System.out.println("Enter n:");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			if (i % 2 == 1) {
				System.out.print(i + " ");
			}
			sc.close();
		}
		}
		
	}

