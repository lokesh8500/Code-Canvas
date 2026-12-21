package loopingStatement;

public class DigitSum {
	public static void main(String[] args) {
		int num = 12;
		int sum=0;
		while(num>0)
		{
			int ld = num % 10;
			sum=sum+ld;
			num=num/10;
		}
		System.out.println(sum);
	}
}
