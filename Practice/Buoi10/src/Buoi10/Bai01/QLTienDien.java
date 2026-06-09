package Buoi10.Bai01;
import java.util.*;
public class QLTienDien 
{
	public static void main(String[] args)
	{
		ListKH LKH = new ListKH();
		Scanner in = new Scanner(System.in);
		int otp;
		do
		{
			System.out.println("\t\t\t|=============Option============|");
			System.out.println("\t\t\t|0.THOAT                        |");
			System.out.println("\t\t\t|1.Them Khach Hang Viet Nam     |");
			System.out.println("\t\t\t|2.Them Khach Hang Nuoc Ngoai   |");
			System.out.println("\t\t\t|3.Hien Thi Danh Sach Khach Hang|");
			System.out.println("\t\t\t|        Choose It Now !!!      |");
			System.out.println("\t\t\t|===============================|");
			otp=in.nextInt();
			switch(otp)
			{
			case 1: LKH.addKH(otp);break;
			case 2: LKH.addKH(otp);break;
			case 3: LKH.Output();;break;
			}
		}while(otp!=0);
	}
	
}
