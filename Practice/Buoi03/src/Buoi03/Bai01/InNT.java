package Buoi03.Bai01;
import java.util.Scanner;
import java.lang.Math;
public class InNT 
{	
	public int Input()
	{
		Scanner so = new Scanner(System.in);
		int n=so.nextInt();
		return n;
	}
	
	
	public boolean CheckNT(int n)
	{
		if(n<=1)
		{
			return false;
		}
		for(int i=2;i<=(Math.sqrt(n));i++)
		{
			if(n%i==0)
				return false;
		}
		return true;
	}
	
	public static void main(String[] arr)
	{
		System.out.println("Nhap so can kiem tra: ");
		InNT x= new InNT();
		int n=x.Input();
		
		if((x.CheckNT(n))==true)
		{
			System.out.println(n+" la so nguyen to.");
			System.out.println("Cac so nguyen to nho hon n la:");
			for(int i=1;i<n;i++)
			{
				if(x.CheckNT(i))
				{
					System.out.print(" "+i);
				}
			}
		}
		else
			System.out.println(n+" khong la so nguyen to!");	
	}
}

