
public class Pattern7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i, j, k;
		for (i = 1; i <= 5; i++) {
			k = i;
			for (j = 1; j <= 5; j++) {
				System.out.print(k + " ");
				k += 5;//every value in blocks is incremented by 5
			}
			System.out.println();
		}

	}

}
