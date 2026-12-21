package loopingStatement;

public class DigitCount {
	public static void main(String[] args) {
		int num = 1234567889;
		int count=0;
		while(num>0)
		{
			int ld = num % 10;
			count++;
			num=num/10;
		}
		System.out.println(count);
	}
}
