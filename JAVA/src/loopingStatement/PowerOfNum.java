package loopingStatement;

public class PowerOfNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 5;
		int power = 3;
		int ans = 1;
		for(int i = 1;i<=power;i++)
		{
			ans = ans * num;
		}
		System.out.println(ans);
	}

}
