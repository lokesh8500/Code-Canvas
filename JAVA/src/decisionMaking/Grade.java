package decisionMaking;

public class Grade {
	public static void main(String[] args) {
		int grade=50;
		
		if(grade<=100 && grade>=90)
		{
			System.out.println("GRADE A");
		}
		else if(grade<=89 && grade>=80)
		{
			System.out.println("GRADE B");
		}
		else if(grade<=79 && grade>=70)
		{
			System.out.println("GRADE C");
		}
		else if(grade<=69 && grade>=35)
		{
			System.out.println("GRADE D");
		}
		else if(grade<=35)
		{
			System.out.println("FAIL");
		}
	}
}
