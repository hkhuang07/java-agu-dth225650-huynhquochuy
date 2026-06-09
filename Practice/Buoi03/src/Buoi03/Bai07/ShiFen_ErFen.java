package Buoi03.Bai07;
import java.util.*;
public class ShiFen_ErFen 
{
	public int ThapPhan(int n)
	{	
		int shifen=0;	
		int p=0;
		while(true)
		{
			if(n==0)
			{
				break;
			}
			else
			{
				int temp = n%10;
				shifen +=temp*Math.pow(2, p);
				n=n/10;
				p++;
			}
		}
		return shifen;
	}
	public void NhiPhan(int n)
	{
		int nhiphan[] = new int[40];
		int x=0;
		while(n>0)
		{
			nhiphan[x++]=n%2;
			n=n/2;
		}
		for(int i=x-1;i>=0;i--)
		{
			System.out.print(nhiphan[i]);
		}
	}
	
	public int InPut()
	{
		Scanner s = new Scanner(System.in);
		int x=s.nextInt();
		return x;
	}
	
	
	public static void main(String arr[])
	{
		ShiFen_ErFen so = new ShiFen_ErFen();
		System.out.println("Nhap vao lua chon cua ban:");
		System.out.println("1.Nhi Phan sang Thap Phan");
		System.out.println("2.Thap Phan sang Nhi Phan");
		int a=so.InPut();
		switch(a)
		{
			case 1:
			{
				System.out.println("Nhap vao so nhi phan can chuyen");
				int b=so.InPut();
				System.out.println("Gia tri thap phan cua "+b+" la: "+so.ThapPhan(b));
				System.out.println(" ");
				break;
			}
			case 2:
			{
				System.out.println("Nhap so thap phan can chuyen: ");
				int c=so.InPut();
				System.out.println("Gia tri nhi phan cua "+c+" la: ");
				so.NhiPhan(c);
				System.out.println();
				break;
			}
			default: System.out.println("Lua chon khong phu hop");
		}	
	}
}

