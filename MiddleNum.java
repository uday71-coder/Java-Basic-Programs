import java.util.Scanner;

public class MiddleNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a,b,c;
		System.out.println("Enter a, b, c values: ");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if((a>b)&&(a<c)||(a>c)&&(a<b)) {
			System.out.println("a is middle number.");
		}else if((b>a)&&(b<c)||(b>c)&&(b<a)) {
			System.out.println("b is middle number.");
		}else {
			System.out.println("c is middle number.");
		}
		sc.close();
	}

}
