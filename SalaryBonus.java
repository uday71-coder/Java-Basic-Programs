import java.util.Scanner;

public class SalaryBonus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double salary, bonus;
		System.out.println("Enter the Salary:");
		salary = sc.nextDouble();
		bonus = 0.7 * salary;
		System.out.println("Bonus on salary= " + bonus);
		sc.close();

	}

}
