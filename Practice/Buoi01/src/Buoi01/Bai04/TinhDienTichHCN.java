package Buoi01.Bai04;
import java.util.Scanner;
public class TinhDienTichHCN 
{
	public float nhapSo()
	{
		float n;
		Scanner so1 = new Scanner(System.in);
		n=so1.nextFloat();
		return n;
	}
	public float tinhDienTich(float d, float r)
	{
		float S;
		S=d*r;
		return S;
	}
	public static void main(String[] a)
	{
		float dai,rong,dientich;
		TinhDienTichHCN hcn =new TinhDienTichHCN();
		System.out.print("Nhap chieu dai: ");
		dai=hcn.nhapSo();
		System.out.print("Nhap chieu rong: ");
		rong=hcn.nhapSo();
		dientich= hcn.tinhDienTich(dai, rong);
		System.out.println("Dien tich = " +dientich);
	}
}
