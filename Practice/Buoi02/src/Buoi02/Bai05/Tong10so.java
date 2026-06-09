package Buoi02.Bai05;

public class Tong10so 
{
	public static int tinhTong()
	{
		int tong=0;
		for(int i=0;i<=20;i++)
		{	
			if(i%2==0)
				tong=tong+i;
		}
		return tong;
	}
	public static void main(String[] arr)
	{
		System.out.println("Tong = "+tinhTong());
	}
}
