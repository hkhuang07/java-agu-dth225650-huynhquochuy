package Buoi11;
import java.util.*;
public class QLKH 
{	
	
	public static void main(String[] args)
	{ 	
		ListKH lkh =new ListKH();
		Scanner in = new Scanner(System.in);
		int tmp;
		do
		{	
			System.out.print("\n\t\t|========================|\t\t\n");
			System.out.print("\t\t|0.Thoat Chuong Trinh    |\t\t\n");
			System.out.print("\t\t|1.Them Khach Viet Nam   |\t\t\n");
			System.out.print("\t\t|2.Them Khach Nuoc Ngoai |\t\t\n");
			System.out.print("\t\t|3.Hien Thi Danh Sach    |\t\t\n");
			System.out.print("\t\t|4.Tong So Luong Khach   |\t\t\n");
			System.out.print("\t\t|5.Khach T.Tien Cao Nhat |\t\t\n");
			System.out.print("\t\t|6.Khach T.Thu Thap Nhat |\t\t\n");
			System.out.print("\t\t|========================|\t\t\n");
			tmp=in.nextInt();
			switch(tmp)
			{
				case 1:
					lkh.AddList(1); break;
				case 2:
					lkh.AddList(2); break;
				case 3:
					lkh.ReadList(); break;
				case 4:
					lkh.Sum(); break;
				case 5:
					lkh.TTienCao(); break;
				case 6:
					lkh.TThuThap(); break;
			}
		}while(tmp!=0);
		System.out.print("\n");
	}
}
