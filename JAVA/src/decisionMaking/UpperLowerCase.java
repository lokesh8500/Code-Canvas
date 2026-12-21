package decisionMaking;

public class UpperLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char ch ='a';
		if(ch>='a' && ch<='z')
		{
			System.out.println(ch+" is lowercase");
		}
		else if(ch>='A' && ch<='Z')
		{
			System.out.println(ch+" is Uppercase");
		}
		else
		{
			System.out.println("enter valid alphabet");
		}
	}

}
