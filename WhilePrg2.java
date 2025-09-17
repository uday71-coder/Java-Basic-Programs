import java.util.Scanner;

public class WhilePrg2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n, m, ld, rev = 0;
		System.out.println("Enter the n value: ");
		n = sc.nextInt();
		m = n;// assign n to m because after while loop n becomes zero.
		while (n > 0) {
			ld = n % 10;
			rev = (rev * 10) + ld;
			n = n / 10;

		}
		System.out.println("Reverse of " + m + " is: " + rev);
		sc.close();
		
		/*
		Scanner sc = new Scanner(System.in);
		int n, m, ld, rev = 0;
		System.out.println("Enter the n value: ");
		n = sc.nextInt();
		StringBuffer s=new StringBuffer(n+"");
		s.reverse();
		System.out.println("Revers number: "+s);
		if(s.equals(n+"")) {
			
		}
		*/

	}

}
