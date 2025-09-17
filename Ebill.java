import java.util.Scanner;

public class Ebill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int prevReading, currReading, totalUnitsConsumed;
		double perUnitCost, billAmount;
		perUnitCost = 8;
		System.out.println("Enter Previous month reading:");
		prevReading = sc.nextInt();
		System.out.println("Enter current month reading:");
		currReading = sc.nextInt();
		totalUnitsConsumed = currReading - prevReading;
		billAmount = totalUnitsConsumed * perUnitCost;
		System.out.println("Previous Month Reading = " + prevReading);
		System.out.println("Current Reading = " + currReading);
		System.out.println("Total Units Consumed = " + totalUnitsConsumed);
		System.out.println("Per Unit Cost = " + perUnitCost);
		System.out.println("______________________________________________");
		System.out.println("Total Bill Amount = " + billAmount);
		sc.close();
		

	}

}
