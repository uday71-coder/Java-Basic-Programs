
//calculate 1-2+3-4+5-.......+-n
import java.util.Scanner;

public class SignLogic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int i, n, sign = 1, sum = 0;
		System.out.println("Enter n value:");
		n = sc.nextInt();
		for (i = 1; i <= n; i++) {
			System.out.println(i * sign);
			sum = sum + (i * sign);
			sign = sign * -1;
			sc.close();
		}
		System.out.println("Sum = " + sum);
		

	}

}
