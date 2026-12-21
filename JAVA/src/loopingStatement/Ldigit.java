package loopingStatement;

public class Ldigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 121;
		int max = 0;
		while(num>0)
		{
			int ld = num % 10;
			if(ld>max){
				max=ld;
			}
			num=num/10;
		}
		System.out.println(max);
	}

}
