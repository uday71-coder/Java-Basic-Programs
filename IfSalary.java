import java.util.Scanner;

public class IfSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double salary, bonus;
		System.out.println("Enter Salary:");
		salary = sc.nextDouble();
		if (salary >= 10000) {
			bonus = 0.40 * salary;
			System.out.println("Bonus = " + bonus);
		}
		if (salary >= 5000 && salary < 10000) {
			bonus = 0.30 * salary;
			System.out.println("Bonus = " + bonus);
		}
		if (salary >= 2000 && salary < 5000) {
			bonus = 0.30 * salary;
			System.out.println("Bonus = " + bonus);
		} else if (salary < 2000) {
			bonus = 0.10 * salary;
			System.out.println("Bonus = " + bonus);
		}
		sc.close();

	}

}
