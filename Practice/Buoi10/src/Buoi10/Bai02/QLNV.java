package Buoi10.Bai02;
import java.util.*;
public class QLNV 
{
	public static void main(String[] args) 
	{
		ListNV L = new ListNV();
		Scanner in = new Scanner(System.in);
		int otp;
		do
		{
			System.out.println("\t\t\t|===========Option============|");
			System.out.println("\t\t\t|0.THOAT                      |");
			System.out.println("\t\t\t|1.Them Nhan Vien Ky Thuat    |");
			System.out.println("\t\t\t|2.Them Nhan Vien Ban Hang    |");
			System.out.println("\t\t\t|3.Hien Thi Danh Sach         |");
			System.out.println("\t\t\t|=============================|");
			otp=in.nextInt();
			switch(otp)
			{
				case 1:L.addNV(otp); break;
				case 2:L.addNV(otp); break;
				case 3:L.Output(); break;
			}
		}while(otp!=0);
		System.out.print("\n");
	}
}
