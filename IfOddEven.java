import java.util.Scanner;
public class IfOddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("Enter n value:");
		n=sc.nextInt();
		if(n%2==0) {
			System.out.println("The number is even.");
		}
		if(n%2!=0) {
			System.out.println("The number is odd.");
		}
		sc.close();

	}

}
