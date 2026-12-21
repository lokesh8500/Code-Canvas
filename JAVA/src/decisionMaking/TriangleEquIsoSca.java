package decisionMaking;

public class TriangleEquIsoSca {

	public static void main(String[] args) {
		int a = 60, b = 100, c = 100;
		if(a==b && b==c) {
			System.out.println("triangle is equivilant");
		}
		else if(a==b || b==c || a==c)
		{
			System.out.println("triangle is isoscale");
		}
		else
		{
			System.out.println("triangle is scalene");
		}
	}

}
