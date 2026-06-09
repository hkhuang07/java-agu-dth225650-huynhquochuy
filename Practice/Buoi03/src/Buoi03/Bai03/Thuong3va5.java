package Buoi03.Bai03;
import java.util.*;
public class Thuong3va5
{
	public int InPut()
	{
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		return n;
	}
	
	public static void main(String[] arr)
	{
		Thuong3va5 so = new Thuong3va5();
		System.out.println("Nhap a: ");
		int a = so.InPut();
		System.out.println("Nhap b: ");
		int b = so.InPut();
		
		for(int i=a;i<=b;i++)
		{
			if((i%3==0)||(i%5==0))
			{
				System.out.print(i+" ");
			}
		}
	}
}
