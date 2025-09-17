
public class Fun6 {
	public static int total(int sub1,int sub2,int sub3) {
		int total=sub1+sub2+sub3;
		return total;
		
	}
	public static double avg(int sub1,int sub2,int sub3) {
		int total=sub1+sub2+sub3;
		double avg=total/3.0;
		return avg;
		
	}

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//write to calculate total and avg using fun
		int sub1,sub2,sub3,total;
		double avg;
		
		
		System.out.println("Total Marks = "+total(sub1=90,sub2=89,sub3=65));
		System.out.println("Average Marks = "+avg(sub1=90,sub2=89,sub3=65));
		
		
		

	}

}
