import java.util.Arrays;

public class Arrays1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 4, 8, 1, 9, 3, 2, 7 };
		String nums = Arrays.toString(a);
		System.out.println("nums=" + nums);

		Arrays.sort(a);
		System.out.println("After sorting: " + Arrays.toString(a));

		int num = 4;
		int index = Arrays.binarySearch(a, num);
		if (index == -1) {
			System.out.println(" num not found");
		} else {
			System.out.println(" num found at index = " + index);
		}
		int b[] = Arrays.copyOf(a, 7);
		System.out.println("b[]: " + Arrays.toString(b));

		int c[] = Arrays.copyOf(a, 4);
		System.out.println("c[]: " + Arrays.toString(c));

		int d[] = Arrays.copyOfRange(a, 2, 6);//
		System.out.println("d[]: " + Arrays.toString(d));

		int x[] = { 1, 2, 3, 4 };
		int y[] = { 1, 2, 3, 4 };

		System.out.println(" x[] and y[] are equal: " + Arrays.equals(x, y));

		long lst[] = new long[10];

		Arrays.fill(lst, 20);
		System.out.println("lst[]: " + Arrays.toString(lst));

	}

}
