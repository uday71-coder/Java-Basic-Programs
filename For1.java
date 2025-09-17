
//print 1-n numbers.
import java.util.Scanner;

public class For1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n,i;
		System.out.println("Enter the n value:");
		n = sc.nextInt();
		for ( i = 1; i <= n; i++) {
			System.out.println(i);
		}
		sc.close();

	}

}
