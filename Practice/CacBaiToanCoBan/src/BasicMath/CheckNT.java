package BasicMath;
import java.util.Scanner;
import java.lang.Math;
public class CheckNT
{
	public int nhapSo()
	{
		int n;
		Scanner m = new Scanner(System.in);
		n = m.nextInt();
		return n;
	}
	
	
	boolean checksoNT(int x)
	{	
		if(x<=1)
		return false;
		for(int i=2;i<=(Math.sqrt(x));i++)
				if(x%i==0)
				{
					return false;
				}
		return true;		
	}
	
	
	public static void main(String[] h)
	{ 
		CheckNT t = new CheckNT();
		
		System.out.println("Nhap vao so can kiem tra: ");
		int n=t.nhapSo();
		
		if(t.checksoNT(n)==false)
			System.out.println( n +" khong phai so nguyen to");
		else
			System.out.println( n +" la so nguyen to");
	}
	
}