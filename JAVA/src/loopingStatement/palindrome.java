package loopingStatement;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 121, copy=num;
		int rev=0;
		while(num>0)
		{
			int ld = num % 10;
			rev=rev*10+ld;
			num=num/10;
		}
		if(rev==copy) {
			System.out.println("Number is Palindrome");
		}
	}

}
