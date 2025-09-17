
public class Funprg5 {
	public static double calculateBonus(double salary, double bonusPercent) {
		double bonus = salary * bonusPercent;
		return bonus;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double b1;
		b1 = calculateBonus(15000.00, 0.20);
		System.out.println("Bonus = " + b1);

	}

}
