package HangHoa;
import java.util.*;
public class ListGD 
{
	HangHoa hh[]= new HangHoa[100];
	private int CountHH; int sum1, sum2,sum;
	public ListGD()
	{	
		CountHH=0;
		for(int i=0;i<100;i++)
		{
			hh[i]= new HangHoa();
		}
	}
	public void AddHH(int tmp)
	{
		if(CountHH>100)
		{
			System.out.print("Do Not Have Enough Memories!");
		}
		else 
		{
			if(tmp==1)
			{
				hh[CountHH]=new HangHoa();
				Locate lo = new Locate();
				hh[CountHH]=lo;
				lo.Input();
				lo.getThanhTien();
				sum1+=lo.SoLuong;
			}
			else if(tmp==2)
			{
				hh[CountHH]= new HangHoa();
				Internation inter = new Internation();
				hh[CountHH]=inter;
				inter.Input();
				inter.getThanhTien();
				sum2+=inter.SoLuong;
			}
		}
	}
	public void ReadList()
	{
		for(int i=0;i<CountHH;i++)
		{
			System.out.print("Hang Hoa Thu: "+(i+1)+": \n");
			System.out.print(hh[i].Output());
		}
	}
	public void ThanhTienCao()
	{
		double max=0;
		for(int i=0;i<CountHH;i++)
		{
			if(hh[i].ThanhTien>max)
			{
				max=hh[i].ThanhTien;
				System.out.print("Khach Hang Co Thanh Tien Cao Nhat La: \n"+hh[i].Output());
			}
		}
	}

	
}
