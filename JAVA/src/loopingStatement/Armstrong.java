package loopingStatement;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=153,count=0,sum=0,copy=num,copy2=copy;
		while(num!=0)
		{
			num=num/10;
			count++;
		}
		
		while(copy!=0)
		{
			int ld = copy % 10;
			int pow = 1;
			for(int i=1;i<=count;i++)
			{
				pow=pow*ld;
			}
			sum=sum+pow;
			copy=copy/10;
		}
		if(sum==copy2)
		{
			System.out.println("armstrong");
		}
		else
		{
			System.out.println("not armstrong");
		}
	}

}
