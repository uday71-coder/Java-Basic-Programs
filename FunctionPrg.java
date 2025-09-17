import java.util.Scanner;
public class FunctionPrg {
	public static void areatri(){
		Scanner sc = new Scanner(System.in);
		double base, height, area;
		System.out.println("Enter the value of Base:");
		base = sc.nextDouble();
		System.out.println("Enter the value for height:");
		height = sc.nextDouble();
		area = 0.5 * base * height;
		System.out.println("Area Of Triangle=" + area);
		
	}
	public static void areacir() {
		Scanner sc=new Scanner(System.in);
		double radius,areaOfCir;
		System.out.println("Enter Radius:");
		radius = sc.nextDouble();
		areaOfCir = 3.14 * radius * radius;
		System.out.println("Area Of Circle = " + areaOfCir);
		
	}
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		areacir();
		System.out.println("-".repeat(20));
		areatri();
		System.out.println("-".repeat(20));
		areacir();
		System.out.println("-".repeat(20));
		areatri();
		

	}

}
