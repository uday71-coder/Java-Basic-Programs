import java.util.Scanner;

public class Vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char ch;
		System.out.println("Enter alphabet:");
		ch = sc.next().charAt(0);
		if ("aeiouAEIOU".contains("" + ch)) {
			System.out.println("Vowel:" + ch);
		} else {
			System.out.println("Consonant:" + ch);
		}
		sc.close();

	}

}
