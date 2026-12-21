package loopingStatement;

public class Fibonaki {
	public static void main(String[] args) {
		int num = 10;
		int last = 1;
		int first = 0;
		int sum = 0;
		for(int i=0;i<=num;i++)
		{
			System.out.println(sum);
			sum = first + last;
			last=first;
			first = sum;
//			if(sum == num) 
//			{
//				System.out.println("is palindrome");
//				break;
//			}
		}
		
	}
}
