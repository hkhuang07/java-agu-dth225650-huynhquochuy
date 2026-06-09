package Buoi04.Bai01;

import java.util.Scanner;

public class BaiTapMang 
{public int inPut()
{
	int num;
	do 
	{
		System.out.print("Nhap so phan tu mang >0:");
		Scanner n= new Scanner(System.in);
		num=n.nextInt();
	}while(num<0);
	return num;
}


public void nhapMang(int[] a)
{
	int so1;
	Scanner in = new Scanner(System.in);
		for(int i=0;i<a.length;i++)
		{
			System.out.print("a["+i+"]=");
			so1 = in.nextInt();
			a[i]=so1;
		}
}

public void inMang(int[] a)
{
	for(int i=0;i<a.length;i++)
		System.out.print(a[i]+" ");
	System.out.print("\n");
}

public void sapXepTang(int[] a)
{
	int tg;
	for(int i=0;i<a.length;i++) 
	{
		for(int j =i+1;j<a.length;j++)
		{
			if(a[i]>a[j])
			{
				tg=a[i];
				a[i]=a[j];
				a[j]=tg;
			}
		}
	}
}

public int timMax(int[] a)
{
	int max;
	max=a[0];
	for(int i=1;i<a.length;i++)
		if(a[i]>max)
			max=a[i];
	return max;
}
public int timMin(int[] a)
{
	int min;
	min=a[0];
	for(int i=1;i<a.length;i++)
		if(a[i]<min)
			min=a[i];
	return min;
}
public static void main(String[] args) {
	// TODO Auto-generated method stub
	int n;
	BaiTapMang mang = new BaiTapMang();
	
	n=mang.inPut();
	
	int a[]=new int[n];
	
	mang.nhapMang(a);
	
	System.out.print("Mang vua nhap: ");
	mang.inMang(a);
	
	System.out.print("Mang vua sap xep tang dan: ");
	mang.sapXepTang(a);
	mang.inMang(a);
	System.out.println("So lon nhan trong mang: "+mang.timMax(a));
	System.out.println("So nho nhan trong mang: "+mang.timMin(a));
}

}


