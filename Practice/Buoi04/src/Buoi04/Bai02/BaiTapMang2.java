package Buoi04.Bai02;
import java.util.*;
import java.lang.Math;
public class BaiTapMang2 
{	
	public int Nhap()
	{
		int n;
		Scanner x = new Scanner(System.in);
		n=x.nextInt();
		return n;
	}
	public int InPut()
	{
		int num;
		do 
		{
			System.out.println("Nhap so phan tu mang >0: ");
			Scanner n = new Scanner(System.in);
			num = n.nextInt();
		}while(num<0);
		return num;
	}
	
	public void NhapMang(int[] a)
	{
		int so;
		Scanner n = new Scanner(System.in);
		for(int i=0; i<a.length; i++)
		{
			System.out.print("\nPhan tu a["+(i)+"]= ");
			so=n.nextInt();
			a[i]=so;
		}
	}
	
	public  void XuatMang(int[] a)
	{
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
	
	
	
	public void sapXepTang(int[] a)
	{
		int x;
		for(int i=0;i<a.length;i++)
		{	for(int j=i+1;j<(a.length);j++)
				if(a[i]>a[j])
				{
					x=a[i];
					a[i]=a[j];
					a[j]=x;
				}
		}
	}
	
	public void sapXepGiam(int[] a)
	{
		int x;
		for(int i=0;i<a.length;i++)
		{	for(int j=i+1;j<(a.length);j++)
				if(a[i]<a[j])
				{
					x=a[i];
					a[i]=a[j];
					a[j]=x;
				}
		}
	}
	
	
	
	public int demLe(int[] a)
	{
		int dem=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2!=0)
				dem++;
		}return dem;
	}
	
	public int demChan(int[] a)
	{
		int dem=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
				dem++;
		}return dem;
	}
	
	
	
	public int tongMang(int[] a)
	{
		int tong=0;
		for(int i=0;i<a.length;i++)
			tong=tong+a[i];
		return tong;
	}
	
	
	
	public boolean CheckNT(int n)
	{
			if(n<=1)
				return false;
		for(int j=2;j<=Math.sqrt(n);j++)
			{	
				if(n%2==0)
					return false;
			}
		return true;	
	}
	
	public int demSNT(int[] a)
	
	{	int dem=0;
		for(int i=0; i<(a.length);i++)
		{
			if(CheckNT(a[i])==true)
				dem=dem+1;
		}return dem;
	}
	
	public void inSNT(int[] a)
	{	
		for(int i=0; i<(a.length);i++)
		{
			if(CheckNT(a[i])==true)
				System.out.print(a[i]+" ");	
		}
	}
	
	
	
	
	public boolean CheckHH(int n)
	{
		int tong=1;
		if(n<=1)
			return false;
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
	
	public int demSHH(int[] a)
	
	{	int dem=0;
		for(int i=0; i<(a.length);i++)
		{
			if(CheckHH(a[i])==true)
				dem=dem+1;
		}return dem;
	}
	
	public void inSHH(int[] a)
	{	
		for(int i=0; i<(a.length);i++)
		{
			if(CheckHH(a[i])==true)
				System.out.print(a[i]+" ");	
		}
	}
	
	
	
	
	
	public void timX(int[] a,int x)
	{	
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==x)
			{	System.out.println("Tim thay x o vi tri a["+i+"]");
				break;
			}
		}
	}
	
	public int demX(int[] a, int x)
	{
		int dem=0;
		for(int i=0;i<a.length;i++)
		{
			if(x==a[i])
				dem++;
		}return dem;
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
	
	public void themXDau(int[]a,int x)
	{
		int size = a.length + 1;
		int[] b = new int [size];
		int msize = a.length < b.length ? a.length : b.length;
		System.arraycopy(a, 0, b, 1, msize);
		b[0] = x;
		a = b;
	}
	
	public void themXViTriK(int[]a, int x,int k)
	{
		int size = a.length + 1;
		int[] b = new int [size];
		System.arraycopy(a, 0, b, 0, k+1);
		b[k+1] = x;
		System.arraycopy(a, k+1, b, k+2, a.length - (k+1));
		a = b;
	}
	
	public int[] xoaCuoiMang(int[] a)
	{
		int size = a.length - 1;
		int[] b = new int [size];
		System.arraycopy(a, 0, b, 0, size);
		a = b;
		return a;
	}
	
	public int[] xoaDauMang(int[] a)
	{
		int size = a.length - 1;
		int[] b = new int [size];
		System.arraycopy(a, 1, b, 0, size);
		a = b;
		return a;
	}
	
	public int[] xoaViTriK(int[] a, int k)
	{
		int size = a.length - 1;
		int[] b = new int [size];
		System.arraycopy(a, 0, b, 0, k);
		System.arraycopy(a, k+1, b, k, a.length - (k + 1));
		a = b;
		return a;
	}
	
	public static void main(String[] args)
	{
		int n;
		BaiTapMang2 mang = new BaiTapMang2();
		
		n=mang.InPut();
		
		int a[]= new int[n];
		
		System.out.println("------NHAP MANG------");
		mang.NhapMang(a);;
		System.out.println("\n-------XUAT MANG------");
		mang.XuatMang(a);
		
		System.out.println("\n------MANG SAP XEP TANG------");
		mang.sapXepTang(a); mang.XuatMang(a);
		System.out.println("\n------MANG SAP XEP GIAM------");
		mang.sapXepGiam(a); mang.XuatMang(a);
		
		int le =mang.demLe(a);
		System.out.println("\nSo phan tu le cua mang: "+le); 
		int chan=mang.demChan(a);
		System.out.println("\nSo phan tu chan cua mang: "+chan);
		
		int tong=mang.tongMang(a);
		System.out.println("\nTong cac phan tu mang la: "+tong);
		
		int dem=mang.demSNT(a);
		System.out.print("\nSo so nguyen to co trong mang: "+dem);
		System.out.print("\nCac so nguyen to co trong mang :"); mang.inSNT(a);
		
		int count=mang.demSHH(a);
		System.out.print("\nSo so hoan hao co trong mang: "+count);
		System.out.print("\nCac so hoan hao co trong mang :"); mang.inSHH(a);
		
		System.out.println("\nNhap so can tim trong mang");
		int t=mang.Nhap();
		mang.timX(a,t);
		int solan=mang.demX(a,t);
		System.out.println("\nSo lan xuat hien cua x trong mang la: "+solan);	
	}
}
