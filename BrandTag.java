import java.util.Scanner;

public class BrandTag {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String brandname, tagline;
		System.out.println("Enter the brand name:");
		brandname = sc.nextLine();
		System.out.println("Enter the Tagline:");
		tagline = sc.nextLine();
		System.out.println("{" + brandname + "}" + " - {" + tagline + "}");
		sc.close();

	}

}
