
public class MethodOverload {
	public static void sum(int x, int y) {
		System.out.println("Sum of 2 int : " + (x + y));
	}

	public static void sum(int x, int y, int z) {
		System.out.println("Sum of 3 int : " + (x + y + z));
	}

	public static void sum(double x, double y) {
		System.out.println("Sum of 2 double : " + (x + y));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 20, b = 69, c = 48;
		double d1 = 1.236, d2 = 3.147;
		sum(a, b);
		sum(a, b, c);
		sum(d1, d2);

	}

}
