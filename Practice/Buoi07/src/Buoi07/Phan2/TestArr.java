package Buoi07.Phan2;
import java.util.*;
public class TestArr 
{
	public int Input()
	{
		int n;
		do
		{
			Scanner s = new Scanner(System.in);
			n=s.nextInt();	
		}while(n<0);
	return n;
	}
	public void Output(int x)
	{
		System.out.println("x \t");
	}
	public void NhapMang(int[] a)
	{
		TestArr arr = new TestArr();
		for(int i=0;i<a.length;i++)
		{
			System.out.print("Nhap phan tu thu a["+i+"] vao danh sach: ");
			a[i]=arr.Input();
		}
	}
	public void XuatMang(int[] a)
	{
		System.out.println("Danh sach cac phan tu nhu sau: ");
		for(int i=0;i<a.length;i++)
		{
			System.out.println("Phan tu thu a["+i+"] la: "+a[i]);
		}
	}
	public boolean CheckHH(int x)
	{	
		int tong=1;
		if(x==1)
			return false;
		for(int i=2;i<Math.sqrt(x);i++)
		{
			if(x%i==0)
				tong+=i+(x/i);
		}
		if(x==tong)
			return true;
		else
			return false;
	}
	public void DemHH(int a[])
	{	
		int dem=0;
		System.out.print("Cac so hoan hao trong mang la: ");
		for(int i=0;i<a.length;i++)
		{
			if(CheckHH(a[i])==true)
			{	dem=dem+1;
				System.out.print(a[i]+" ");
			}
		}
		System.out.println("\nSo luong so hoan hao la: "+dem);
	}
	
	
	public static void main(String[] args)
	{
		TestArr arr = new TestArr();
		int n;
		System.out.print("Nhap so luong phan tu mang: ");
		Scanner b = new Scanner(System.in);
		n=b.nextInt();
		int a[]=new int[n];
		arr.NhapMang(a);
		System.out.println("----------------------------------------------------");
		arr.XuatMang(a);
		arr.DemHH(a);
	}
	
}
