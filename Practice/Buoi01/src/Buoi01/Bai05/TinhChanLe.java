package Buoi01.Bai05;
import java.util.Scanner;
public class TinhChanLe 
{
	public int nhapSo()
	{
		int n;
		Scanner so1 = new Scanner(System.in);
		n = so1.nextInt();
		return n;
	}
	public void kiemTraChanLe(int so)
	{
		if(so%2==0)
			System.out.println(so+" la so chan");
		else
			System.out.println(so+" la so le");
	}
	public static void main(String[] a)
	{
		int m;
		TinhChanLe t = new TinhChanLe();
		
		System.out.println("Nhap vao so = ");
		m= t.nhapSo();
		
		t.kiemTraChanLe(m);
	}
}
 