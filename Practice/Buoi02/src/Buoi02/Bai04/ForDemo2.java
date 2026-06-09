package Buoi02.Bai04;
import java.util.*;
public class ForDemo2
{
	public int inPut()
	{
		int num;
		do {
			System.out.println("Hãy nhập một số n>0: ");
			Scanner n= new Scanner(System.in);
			num=n.nextInt();
		}while(num<0);
		return num;
	}
	public int tinhTong(int so)
	{
		int tong=0;
		for(int i=0;i<=so;i++)
		{
			tong=tong+i;
		}
		return tong;
	}
	public static void main(String[] arr)
	{
		int n;
		ForDemo2 f1 = new ForDemo2();
		n= f1.inPut();
		System.out.println("Tong = "+ f1.tinhTong(n));
	}
}
