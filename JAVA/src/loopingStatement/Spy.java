package loopingStatement;

public class Spy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=143,sum=0,mul=1;
		while(num>0)
		{
			int ld = num%10;
			sum=sum+ld;
			mul=mul*ld;
			num=num/10;
		}
		if(sum==mul)
		{
			System.out.println("spy");
		}
		else
		{
			System.out.println("not spy");
		}
	}

}
