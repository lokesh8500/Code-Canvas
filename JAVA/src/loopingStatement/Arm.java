package loopingStatement;

public class Arm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 153 ,mul = 1 ,sum = 0;
		while(num>0)
		{ 
			int ld = num%10;
		
			for(int i=1;i<=3;i++)
			{
				mul = mul * ld;
				sum = sum + mul;
			}
			num = num/10;
		}
		System.out.println(sum);
	}

}
