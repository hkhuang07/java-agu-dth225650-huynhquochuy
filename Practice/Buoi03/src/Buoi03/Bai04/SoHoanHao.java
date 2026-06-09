package Buoi03.Bai04;

import java.util.*;
import java.lang.Math;
public class SoHoanHao 
{
	public int Input()
	{
		Scanner s = new Scanner(System.in);
		int x = s.nextInt();
		return x;
	}
	
	public boolean CheckHH(int x)
	{	int tong=1;
		if(x<=1)
			return false;
		for(int i=2;i<(Math.sqrt(x));i++)
		{
			if(x%i==0)
				tong+=i+(x/i);
		}
		if(x==tong)
			return true;
		else
			return false;
		}
	
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		SoHoanHao b = new SoHoanHao();
		System.out.println("Nhap vao so n");
		int n=b.Input();
		int dem=0;
		for(int i=0;i<=n;i++)
		{
			if(b.CheckHH(i))
				{System.out.println(i+" ");	
				dem=dem+1;}
		}
		System.out.println("Cac so hoan hao nho hon n la: "+dem);
	}

}
