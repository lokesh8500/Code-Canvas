package decisionMaking;

class MaxFrom4 {

	public static void main(String[] args) {
		
		int a =100 , b = 49, c = 40, d = 500;
		if(a>b && a>c && a>d)
		{
			if(b>c && b>d)
			{
				System.out.println(b);
			}
			else
			{
				if(c>d)
				{
					System.out.println(c);
				}
				else
				{
					System.out.println(d);
				}
			}
		}
		else if(b>c && b>d)
		{
			if(a>c && a>d)
			{
				System.out.println(a);
			}
			else
			{
				if(c>d)
				{
					System.out.println(c);
				}
				else
				{
					System.out.println(d);
				}
			}
		}
		else if(c>d)
		{
			if(b>d && b>a)
			{
				System.out.println(b);
			}
			else
			{
				if(d>a)
				{
					System.out.println(d);
				}
				else
				{
					System.out.println(a);
				}
			}
			
		}
		else
		{
			if(a>b && a>c)
			{
				System.out.println(a);
			}
			else
			{
				if(b>c)
				{
					System.out.println(b);
				}
				else
				{
					System.out.println(c);
				}
			}
		}

	}

}
