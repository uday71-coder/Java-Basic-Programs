
public class FunPrg3 {
	public static double circle(double radius) {
		double area = 3.14 * radius * radius;
		System.out.println("Area of circle = " + area);
		return area;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double c1, c2;
		c1 = circle(3.6);
		c2 = circle(6.72);
		System.out.println("c1 = " + c1 + " " + "c2 = " + c2);

	}

}
