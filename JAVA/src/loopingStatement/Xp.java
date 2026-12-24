class Xp{
	public static void main(String[] args)
	{
		int num=4231,out=0,mid=0,count=0,num2=num;
		while(true)
		{
			if(count==0)
			{
				while(num>0)
				{
					int ld = num % 10;
					count++;
					num=num/10;
				}
			}
			else{
				for(int i=1;i<=count;i++)
				{
					int ld = num2 % 10;
					if(i==1 || i==count)
						out=out+ld;
					else
						mid=mid+ld;
					num2=num2/10;
				}
				if(out==mid)
					System.out.println("xylem");
				else
					System.out.println("phloem");
			}
		}
	}
}