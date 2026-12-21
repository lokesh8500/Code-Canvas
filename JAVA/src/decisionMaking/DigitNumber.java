package decisionMaking;

public class DigitNumber {

	public static void main(String[] args) {
		
		int num = 0;
		if(num<=9 && num >=0 || num>=-9 && num<=-1)
		{
			System.out.println(num+" is 1-digit ");
		}
		else if(num<=99 && num >=10 || num>=-99 && num<=-10)
		{
			System.out.println(num+" is 2-digit ");
		}
		else if(num<=999 && num >=100 || num>=-999 && num<=-100)
		{
			System.out.println(num+" is 3-digit ");
		}
		else
			System.out.println("Bigger than 3 digit number");

	}

}
