package Buoi02.Bai07;

public class Tongboi5
{
	public static int tinhTong()
	{
		int tong=0;
		for(int i=1;i<=100;i++)
		{
			if(i%5==0)
			tong=tong+i;
		}
		return tong;
	}
	public static void main(String[] arr)
	{
		System.out.println("Tong = "+tinhTong());
	}
}
