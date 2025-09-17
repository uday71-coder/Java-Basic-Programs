
import java.util.Scanner;

public class Pattern3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int i, j;
		for (i = 5; i >= 1; i--) {// rows
			for (j = 1; j <= 5; j++) {// columns
				System.out.print(i + " ");
			}
			System.out.println();
		}
		sc.close();

	}

}
