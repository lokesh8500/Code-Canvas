package decisionMaking;

public class AlphaDigitSpecial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch = '0' ;
		if(ch>='A' && ch<='z')
		{
			System.out.println(ch+ " is alphabet");
		}
		else if(ch>='0' && ch<='9')
		{
			System.out.println(ch+ " is number");
		}
		else
			System.out.println(ch+ " is special character");
	}

}
