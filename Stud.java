import java.util.Scanner;

public class Stud {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String name, result, grade;
		int rollno, sub1, sub2, sub3, total;
		double avg;
		System.out.println("Enter name:");
		name = sc.nextLine();

		System.out.println("Enter Rollno:");
		rollno = sc.nextInt();
		System.out.println("Enter Sub1:");
		sub1 = sc.nextInt();
		System.out.println("Enter Sub2:");
		sub2 = sc.nextInt();
		System.out.println("Enter Sub3:");
		sub3 = sc.nextInt();

		total = sub1 + sub2 + sub3;
		avg = total / 3.0;
		if (sub1 >= 35 && sub2 >= 35 && sub3 >= 35) {
			result = "PASS";
		} else {
			result = "FAIL";
		}

		if (result.equals("PASS")) { // we use (.equals()) method to compare strings.
			if (avg >= 70) {
				grade = "A";
			} else if (avg >= 60) {
				grade = "B";
			} else if (avg >= 50) {
				grade = "C";
			} else {
				grade = "D";
			}
		} else {
			grade = "F";
		}

		System.out.println("Student Progress Report");
		System.out.println("=".repeat(40));
		System.out.println("Name: " + name);
		System.out.println("Roll No:" + rollno);
		System.out.println("Sub1 Marks:" + sub1);
		System.out.println("Sub2 Marks:" + sub2);
		System.out.println("Sub3 Marks:" + sub3);
		System.out.println("Total Marks:" + total);
		System.out.println("Average:" + avg);
		System.out.println("Result:" + result);
		System.out.println("Grade:" + grade);
		sc.close();

	}

}
