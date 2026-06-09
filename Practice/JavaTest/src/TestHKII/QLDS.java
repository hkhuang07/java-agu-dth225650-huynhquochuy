package TestHKII;
import java.util.*;
public class QLDS 
{
	public static void main(String[] args)
	{
		List L = new List();
		Scanner in = new Scanner(System.in);
		int tmp;
		do 
		{
			System.out.print("\t\t|===========================================|\t\t\n");
			System.out.print("\t\t|            0.THOAT                         |\t\t\n");
			System.out.print("\t\t|            1.THEM VE MOT CHIEU             |\t\t\n");
			System.out.print("\t\t|            2.THEM VE KHU HOI               |\t\t\n");
			System.out.print("\t\t|            3.TIM VE THEO NGAY DI           |\t\t\n");
			System.out.print("\t\t|            4.HIEN THI SO LUONG VE          |\t\t\n");
			System.out.print("\t\t|            5.HIEN THI DANH SACH            |\t\t\n");
			System.out.print("\t\t|============================================|\t\t\n");
			tmp=in.nextInt();
			switch(tmp)
			{
			 	case 1: L.AddList(1); break;
			 	case 2: L.AddList(2); break;
			 	case 3: L.SearchVe(); break;
			 	case 4: L.TongSoLuong(); break;
			 	case 5: L.ShowList(); break;
			}
		}while(tmp!=0);
		System.out.print("\n");
	}
}
