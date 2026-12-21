package decisionMaking;

public class ValidTriangle {
	public static void main(String[] args) {
		int angle1 = 60, angle2 = 100, angle3 = 20;
		if(angle1>0 && angle2>0 && angle3>0 &&(angle1+angle2+angle3==180))
		{
			System.out.println("valid Triangle !!!");
		}
		else
		{
			System.out.println("not valid Triangle !!!");
		}
	}
}
