package loopingStatement;

public class R {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		for(int num=1;num<=100;num++)
		{
			int count = 0;
			
			for(int i = 2;i<=num/2;i++)
			{
				if(num%i==0)
				{
					count++;
				}
			}
			if(count==0 && num>1)
			{
				System.out.println(num);
			}
		}
	}

}
