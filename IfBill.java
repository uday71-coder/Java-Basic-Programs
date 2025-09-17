import java.util.Scanner;

public class IfBill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int pread, cread, tuc;
		double perunitcost, billAmount;
		System.out.println("Enter previous month reading:");
		pread = sc.nextInt();
		System.out.println("Enter corrent month reading:");
		cread = sc.nextInt();
		tuc = cread - pread;
		if (tuc >= 800) {
			perunitcost = 20.0;
			billAmount = tuc * perunitcost;
		} else if (tuc >= 500) {
			perunitcost = 15.0;
			billAmount = tuc * perunitcost;
		} else {
			perunitcost = 15.0;
			billAmount = tuc * perunitcost;
		}
		System.out.println("\nElectric Bill");
		System.out.println("-".repeat(40));
		System.out.println("Previous Month reading = " + pread);
		System.out.println("Current Month reading  = " + cread);
		System.out.println("Total Units Consumed   = " + tuc);
		System.out.println("Per Unit Cost          = " + perunitcost);
		System.out.println("-".repeat(40));
		System.out.println("Bill Amount            = " + billAmount);
		sc.close();

	}

}
