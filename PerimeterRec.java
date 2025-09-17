import java.util.Scanner;

public class PerimeterRec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double len, width, perimeterOfRec;
		System.out.println("Enter the length:");
		len = sc.nextDouble();
		System.out.println("Enter the width:");
		width = sc.nextDouble();
		perimeterOfRec = 2 * (len + width);
		System.out.println("Perimeter Of Reactangle = " + perimeterOfRec);
		sc.close();

	}

}
