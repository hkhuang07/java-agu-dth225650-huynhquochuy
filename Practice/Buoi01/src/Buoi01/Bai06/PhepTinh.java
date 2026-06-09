package Buoi01.Bai06;
import java.io.IOException;
import java.util.Scanner;
public class PhepTinh 
{
	public int inPut()
	{
		Scanner scanIn=new Scanner(System.in);
		int num = scanIn.nextInt(); return num;
	}
	public int inPut1()
	{
		try{
			int ch=System.in.read();
			return ch;
		}catch(IOException ie)
		{
			System.out.print("Error"+ie);
			return 0;
		}
	}
	public void thucHien(int a, int b, int ch)
	{
		int kq=0;
		try{
			if((char)ch=='+')
				kq=a+b;
			if((char)ch=='-')
				kq=a-b;
			if((char)ch=='*')
				kq=a*b;
			if((char)ch=='/')
				kq=a/b;
			System.out.println("Phep toan"+a+""+(char)ch+""+b+"="+kq);
		}catch(ArithmeticException ex)
		{
			System.out.print("Khong duoc chia cho 0");
		}
		
	}
	public static void main(String[] arr)
	{
		PhepTinh pt= new PhepTinh();
		int a,b,ch;
		System.out.print("Nhap so a= ");
		a=pt.inPut();
		System.out.print("Nhap so b= ");
		b=pt.inPut1();
		System.out.print("Nhap so mot trong 4 phep toan(+.-.*./): ");
		ch=pt.inPut1();
		pt.thucHien(a,b,ch);
	}
}