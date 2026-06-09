package Buoi02.Bai08;

import java.util.*;

public class SoHoanHao 
{
	public int InPut()
	{
		Scanner so = new Scanner(System.in);
		int b=so.nextInt();
		return b;	
	}
	
	
	
	public static boolean CheckHH(int n)
	{
		int tong=1;
		for(int i=2;i<(Math.sqrt(n));i++)
		{
			if(n%i==0)
			tong+=i+(n/i);
		}
		if(n==tong)
			return true;
		else
			return false;
	}

	
	
	public static void main(String[] args) 
	{
		int n;
		SoHoanHao t = new SoHoanHao();
		System.out.println("Nhap vao so nguyen duong n");
		n=t.InPut();
		System.out.println("Nhung so hoan hao nho hon n la:");
		for(int i=1;i<=n;i++)
		{
			if(t.CheckHH(i))
			{
				System.out.println(" "+i);
			}	
		}
	}
}
