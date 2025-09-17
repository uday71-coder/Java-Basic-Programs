
public class ForEachArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 10, 20, 30 };
		int sum = 0;

		// for each x in a
		for (int x : a) {// x will print each element in array a.
			System.out.println(x);
			sum += x;
		}
		System.out.println("Sum = " + sum);

	}

}
