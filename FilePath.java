import java.util.Scanner;

public class FilePath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String filename, foldername;
		System.out.println("Enter the Folder name:");
		foldername = sc.nextLine();
		System.out.println("Enter the File name:");
		filename = sc.nextLine();
		System.out.println("c:/" + foldername + "/" + filename);
		sc.close();

	}

}
