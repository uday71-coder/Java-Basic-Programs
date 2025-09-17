
public class Pattern14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i, j;
		for (i = 1; i <= 5; i++) {
			for (j = 5; j >= 6 - i; j--) {
				System.out.print(j + " ");
			}
			System.out.println();
		}

	}

}
