package HangHoa;
import java.util.*;
public class QLGDHH 
{
	public static void main(String[] args)
	{
		ListGD lhh = new ListGD();
		Scanner in = new Scanner(System.in);
		int tmp;
		do 
		{
			System.out.print("\t\t|============================================|\t\t\n");
			System.out.print("\t\t|0.Thoat Chuong Trinh                        |\t\t\n");
			System.out.print("\t\t|1.Them Hang Hoa Noi Dia                     |\t\t\n");
			System.out.print("\t\t|2.Them Hang Hoa Nuoc Ngoai                  |\t\t\n");
			System.out.print("\t\t|3.Hien Thi Danh Sach                        |\t\t\n");
			System.out.print("\t\t|4.Tong So Luong Hang Hoa                    |\t\t\n");
			System.out.print("\t\t|5.Thanh Tien Cao Nhat                       |\t\t\n");
			System.out.print("\t\t|============================================|\t\t\n");
			tmp=in.nextInt();
			switch(tmp)
			{
				case 1:
				{
					lhh.AddHH(1);
				}
				case 2:
				{
					lhh.AddHH(2);
				}
				case 3:
				{
					lhh.ReadList();
				}
				case 4:
				{
					lhh.ThanhTienCao();
				}
			}
		}while(tmp==0);
		System.out.print("\n");
	}
	

}
