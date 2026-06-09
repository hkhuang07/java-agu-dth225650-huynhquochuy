package Buoi03.Bai06;
import java.util.Scanner;
public class PhanTichTSNT
{
	public int inPut()
	{
		int num;
		do 
		{
			System.out.println("Hay nhap so n (n>0)");
			Scanner n = new Scanner(System.in);
			num= n.nextInt();
		}while(num<0);
	return num;
	}
	
	public void timThuaSo(int num)
	{
		int so,i;
		so =num;
		i = 2;
		System.out.print(num +"=");
		do {
			if(so%i==0)
			{
				so=so/i;	
				System.out.print(""+i);
				i=1;
				if(so!=1)
					System.out.print("*");
			}
			i++;
		}while(so !=1 );
	}
	
	public static void main(String[] arr)
	{
		int n;
		PhanTichTSNT so = new PhanTichTSNT();
		n=so.inPut();
		so.timThuaSo(n);
	}
}
