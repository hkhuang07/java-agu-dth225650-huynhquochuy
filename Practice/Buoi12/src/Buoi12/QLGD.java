package Buoi12;
import java.util.*;
public class QLGD
{
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		ListGD lgd = new ListGD();
		int tmp;
		do
		{
			System.out.print("\t\t|=======================================================|\t\t\n");
			System.out.print("\t\t|               0.THOAT UNG DUNG                        |\t\t\n");
			System.out.print("\t\t|               1.THEM GIAO DICH DAT                    |\t\t\n");
			System.out.print("\t\t|               2.THEM GIAO DICH NHA                    |\t\t\n");
			System.out.print("\t\t|               3.HIEN THI DANH SACH GIAO DICH          |\t\t\n");
			System.out.print("\t\t|               4.TIM KIEM LOAI DAT                     |\t\t\n");
			System.out.print("\t\t|=======================================================|\t\t\n");
			tmp=in.nextInt();
			switch(tmp)
			{
				case 1: lgd.AddList(1); break;
				case 2: lgd.AddList(2); break;
				case 3: lgd.Output(); break;
				case 4: {lgd.Search();break;}
			}
		}while(tmp!=0);
		System.out.print("\n");
	}
	
}
