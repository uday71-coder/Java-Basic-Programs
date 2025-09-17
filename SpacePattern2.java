import java.util.Scanner;

public class SpacePattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n, i, j, space = 20;
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Number of Lines: ");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			// space logic
			System.out.print(" ".repeat(space--));
			// *logic
			System.out.print("  " + "*".repeat(2 * i - 1) +" ");
			System.out.println();
		}

	}

}
