package BasicMath;
import java.util.Scanner;
import java.lang.Math;
public class CheckChinhPhuong 
{
	public int Input()
	{	int n;
		Scanner t = new Scanner(System.in);
		n=t.nextInt();
		return n;
	}
	
	public void CheckCP(int n)
	{
		float a=(float)(Math.sqrt(n));
		if(a*a==n)
			System.out.println(n +" la so chinh phuong ");
		else
			System.out.println(n +" khong la so chinh phuong");
	}
	
	public static void main(String[] arr)
	{
		CheckChinhPhuong t = new CheckChinhPhuong();
		
		System.out.println("Nhap so can kiem tra ");
		int n=t.Input();
		
	
		t.CheckCP(n);
	}
 }
