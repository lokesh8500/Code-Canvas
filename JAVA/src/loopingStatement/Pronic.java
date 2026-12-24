package loopingStatement;

public class Pronic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 12;
		boolean t = false;
		for(int i=1;i<=num;i++)
		{
			if(i * (i+1) ==num)
			{
				System.out.println("pronic");
				t = false;
				break;
			}
			else {
				t = true;
			}
		}
		if(t) {
			System.out.println("not pronic");
		}
	}

}
