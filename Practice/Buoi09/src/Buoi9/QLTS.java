package Buoi9;
import java.util.Scanner;
public class QLTS 
{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ListTS LTS = new ListTS();
		Scanner in = new Scanner(System.in);
		int opt;
	do
	{
		System.out.println("\t\t\t|=============Option==========|");
		System.out.println("\t\t\t|0.Thoat                      |");
		System.out.println("\t\t\t|1.Them thi sinh chuyen ly    |");
		System.out.println("\t\t\t|2.Them thi sinh chuyen hoa   |");
		System.out.println("\t\t\t|3.Hien thi danh sach thi sinh|");
		System.out.println("\t\t\t|Moi lua chon                 |");
		System.out.println("\t\t\t|=============================|");
		opt=in.nextInt();
		switch(opt)
		{
		case 1: LTS.addTS(opt);break;
		case 2: LTS.addTS(opt);break;
		case 3:LTS.Xuat();break;
		}
	}while(opt!=0);
		}
	
}


