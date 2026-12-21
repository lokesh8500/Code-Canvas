package decisionMaking;

public class CalculatorBySwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1 = 10, num2 = 20, action = 5;
		switch(action) {
		case 1:{
			System.out.println(num1+num2);
			break;
		}
		case 2:{
			System.out.println(num1-num2);
			break;
		}
		case 3:{
			System.out.println(num1*num2);
			break;
		}
		case 4:{
			System.out.println(num1/num2);
			break;
		}
		case 5:{
			System.out.println(num1%num2);
			break;
		}
		default:{
			System.out.println("enter number from 1 to 5");
		}
		}
		
	}

}
