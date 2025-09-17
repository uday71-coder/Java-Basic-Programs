
public class SpacePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i, j, space = 4;
		for (i = 1; i <= 5; i++) {
			System.out.print("  ".repeat(space));//space logic.
			space--;
			for (j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}

	}

}
