

public class FunPrg1 {
	public static void add(int x, int y) {// x & y are parameters
		int z;
		z = x + y;
		System.out.println("Add = " + z);
	}

	public static void square(int n) {
		int sq = n * n;
		System.out.println("Square = " + sq);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add(10, 30);
		square(56);
		square(223);
		add(23, 89);

	}

}
