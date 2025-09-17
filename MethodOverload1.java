import java.util.Arrays;

public class MethodOverload1 {
	public static void sum(int... x) {
		System.out.println("x = " + Arrays.toString(x));// x values will be stored in array.
		int total = 0;
		for (int i : x) {
			total += i;

		}
		System.out.println("Sum = " + total);

	}

	public static void main(String[] args) {

		sum(10, 20);// values will be stored as array sum([10,20]) in x variable.
		sum(5, 63, 5, 89, 63, 524);
		sum(5699,355462);

	}

}
