package BasicMath;

import java.util.Scanner;

public class TimMaxMin 
{	
	public int Input()
	{
		Scanner k = new Scanner(System.in);
		int n=k.nextInt();
		return n;
	}
	
	
	public int Max(int a, int b)
	{
		int max=0;
		if(a>b)
				max=a;
		else
				max=b;
		
		return max;
	}
	
	public int Min(int a, int b)
	{
		int min=0;
		if(a<b)
				min=a;
		else
				min=b;
		
		return min;
	}
	
	public static void main(String[] arr)
	{
		TimMaxMin b = new TimMaxMin();
		
		System.out.println("Nhap so can so sanh");
		int s1=b.Input();
		System.out.println("Nhap so can so sanh tiep theo:");
		int s2=b.Input();
		
		int max=b.Max(s1, s2);
		int min=b.Min(s1, s2);
		
		System.out.println("Max cua hai so la: "+ max );
		System.out.println("Min cua hai so la: "+ min );
	}
	
}
