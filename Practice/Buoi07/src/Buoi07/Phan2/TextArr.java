package Buoi07.Phan2;
import java.util.*;
import java.lang.*;
public class TextArr 
{
	public int InPut()
	{
		int n;
		do
		{
			System.out.print("Nhap so phan tu mang: ");
			Scanner x = new Scanner(System.in);
			n = x.nextInt();			
		}while(n<0);
		return n;
	}
	public void Output(int x)
	{
		System.out.println(" "+x +" ");
	}
	static void NhapMang(int[] a)
	{	int n;
		for(int i=0;i<a.length;i++)
		{
		 System.out.print("\nNhap gia tri phan tu thu "+(i)+": ");
		 Scanner x= new Scanner(System.in);
		 n=x.nextInt();
		 a[i]=n;
		}
	}
	static void XuatMang(int[] a)
	{
		for(int i=0;i<a.length;i++)
		{
			System.out.print("Gia tri phan tu thu "+i+" la: "+a[i]);
			System.out.print("\n");
		}
	}
	public int  Nhapx()
	{
		int x;
		System.out.print(" Nhap vao so can them : ");
		Scanner s = new Scanner(System.in);
		x=s.nextInt();
		return x;
	}
	public void themXCuoi(int[] a, int x)
	{	
		int size=a.length+1;
		int[]b = new int [size];
		int msize=a.length<b.length?a.length:b.length;
		System.arraycopy(a,0,b,0,msize);
		b[b.length-1]=x;
		a=b;
	}
	public int CheckNT(int x)
	{
		if(x<=1)
			return 0;
		for(int i=2;i<=Math.sqrt(x);i++)
		{
			if(x%2==0)
				return 0;
		}
		return 1;
	}
	public int DemNT(int[] a)
	{	int dem=0;
		TextArr arr = new TextArr();
		System.out.print("Cac so nguyen to la: ");
		for(int i=0;i<a.length;i++)
		{	
			if(arr.CheckNT(a[i])==1)
				{
				System.out.print(+a[i]+" ");	
				dem++;
				}
		}
		return dem;
	}

	
	public static void main(String[] args) 
	{
		int n;
		TextArr arr = new TextArr();
		n=arr.InPut();
		
		int a[]= new int[n];
		NhapMang(a);
		XuatMang(a);
		int x=arr.Nhapx();
		arr.themXCuoi(a, x); XuatMang(a);
		int dem= arr.DemNT(a);
		System.out.print("\nSo luong so nguyen to trang mang la: "+dem);
	}

}
