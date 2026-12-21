package loopingStatement;

public class PrimeT {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int org=100;
		for(int j=1;j<=org;j++) {
			
			int num = org;
			boolean isPrime = true;
			if(num <= 1) {
				isPrime = false;
			}
			else
			{
				for(int i = 2; i <= num/2; i++) {
					if(num % i == 0) {
						isPrime = false;
						break;
					}
				}
			}
			if(isPrime == true) {
				System.out.println(j+" is Prime Number");
			}
		}
	}

}
