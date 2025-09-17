
public class Pattern4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i, j, k = 1;
		for (i = 1; i <= 5; i++) {
			for (j = 1; j <= 5; j++) {
				System.out.print(k + " ");//if there is no row order or column order take an extra variable.[k logic]
				k++;
			}
			System.out.println();
		}

	}

}
