package Buoi02.Bai09;
import java.util.Scanner;

public class Tongchanle
{
	public int Input()
	{	
		Scanner so = new Scanner(System.in);
		int t=so.nextInt();
		return t;
	}
	
	
	public static void main(String[] arr)
	{	
		System.out.printf("Nhap so can xet: ");
		Tongchanle n = new Tongchanle();
		int x=n.Input();
		
		if(x%2==0)
		{	int tong=0;
			for(int j=0;j<x;j++)
			{
				if(j%2!=0)
				{
					tong=tong+j;
				}
			}
			System.out.println("1+3+5...n= "+tong);
		}
		else
		{
			int sum=0;
			for(int k=0;k<x;k++)
			{
				if(k%2==0)
				{
					sum=sum+k;
				}
			}
			System.out.println("2+4+6...n= "+sum);
		}
		
	}

}
