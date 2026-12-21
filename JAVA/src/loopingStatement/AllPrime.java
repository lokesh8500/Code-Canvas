package loopingStatement;

public class AllPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 100;
		for(int i=1;i<=num;i++)
		{
			boolean isPrime = true;
			for(int j=2;j<=i/2;j++)
			{
				if(i%j==0)
				{
					isPrime = false;
					break;
				}
			}
			if(isPrime && i!=1) {
				System.out.println(i);
			}
		}
	}

}
