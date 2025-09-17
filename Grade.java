import java.util.Scanner;

public class Grade {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int score;
		System.out.println("Enter the Score:");
		score = sc.nextInt();
		if (score >= 90) {
			System.out.println("Grade: A");
		} else if (score >= 75) {
			System.out.println("Grade: B");
		} else if (score > 50) {
			System.out.println("Grade: B");
		} else {
			System.out.println("Grade: C");
		}
		sc.close();

	}

}
