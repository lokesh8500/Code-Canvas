package loopingStatement;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =2;
		boolean isPrime = true;
		
		if(num <= 1) {
			isPrime = false;
		}else {
			for(int i = 2; i <= num/2; i++) {
				if(num % i == 0) {
					isPrime = false;
					break;
				}
			}
		}
		if(isPrime == true) {
			System.out.println(num+" is Prime Number");
		}else {
			System.out.println(num+" is not Prime Number");
		}
	}

}
