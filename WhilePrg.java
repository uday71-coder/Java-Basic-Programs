import java.util.Scanner;
public class WhilePrg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		
		
		int n,i;
		System.out.println("Enter how many numbers you want to print: ");
		n=sc.nextInt();
		i=1;
		while(i<=n) {
			System.out.println(i);
			i++;
		}
		sc.close();

	}

}
