package loopingStatement;

public class Sdigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num = 55352;
		int min = 0;
		while(num>0)
		{
			int ld = num % 10;
			if(min>ld || min==0){
				min=ld;
			}
			num=num/10;
		}
		System.out.println(min);
	}

}
