package loopingStatement;

public class SumTillDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=1265865865,s=10,sum=0;
		while(true) {
			if(s>9)
			{
				while(num>0)
				{
					int ld=num%10;
					sum=sum+ld;
					num=num/10;
				}
				s=sum;
				num=sum;
				sum=0;
			}
			else
			{
				System.out.println(s);
				break;
			}
		}
	}

}
