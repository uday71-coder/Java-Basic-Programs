import java.util.Scanner;
public class NumDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("Enter the number: ");
		n=sc.nextInt();
		if(n<=9) {
			System.out.println("It is a single digit number.");
		}else if(n<=99) {
			System.out.println("It is a two digit number.");
		}else {
			System.out.println("It is more than two digits.");
			sc.close();
		}
		

	}

}
