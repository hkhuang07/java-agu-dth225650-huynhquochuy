package Buoi02.Bai10;
import java.util.Scanner;

public class TinhGiaiThua
{
	public int Input()
	{	
		Scanner so = new Scanner(System.in);
		int b=so.nextInt();
		return b;
	}
	
	private static int TinhGT(int k) 
	{
		int temp = 1;
		if(k<0)
			{
			return -1;
			}
		else if((k==0)||(k==1))		
			{
			return 1;
			}	
		else 	
			{
				for(int i=2; i<=k; i++) 
				{
				temp*= i;
				}
			}
		return temp;
	}
	
	public static void main(String[] arr)
	{	
		System.out.printf("Nhap so can xet: ");
		TinhGiaiThua n = new TinhGiaiThua();
		int t=n.Input();
		System.out.println("Giai thua cua "+t+" la: "+TinhGT(t));
	}

}
