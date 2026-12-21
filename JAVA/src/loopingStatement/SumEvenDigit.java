package loopingStatement;

public class SumEvenDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 12456;
		int sum=0;
		while(num>0)
		{
			int ld = num % 10;
			if(ld%2==0) {
				sum=sum+ld;
			}
			num=num/10;
		}
		System.out.println(sum);
	}

}
