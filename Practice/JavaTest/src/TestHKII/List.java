package TestHKII;
import java.util.*;
public class List 
{
	VeCapTreo VCT[]= new VeCapTreo[32];
	public int count=0, sum1=0, sum2=0,sum=0;
	public void List()
	{
		for(int i=0;i<32;i++)
		{
			VCT[i]= new VeCapTreo();
		}
	}
	public void AddList(int tmp)
	{
		if(count>32)
			System.out.print(" Full List !!! ");
		else
		{
			if(tmp==1)
			{
				VCT[count]= new VeMotChieu();
				VeMotChieu vmc = new VeMotChieu();
				vmc.Input();
				VCT[count]= vmc;
				sum1++;
			}
			if(tmp==2)
			{
				VCT[count]= new VeKhuHoi();
				VeKhuHoi vkh = new VeKhuHoi();
				vkh.Input();
				VCT[count]=vkh;
				sum2++;
			}
			count++;
			sum++;
		}
	}
	public void TongSoLuong()
	{
		System.out.print("So Luong Ve Mot Chieu: "+sum1+"\n");
		System.out.print("So Luong Ve Khu Hoi: " +sum2+"\n");
	}
	public void ShowList()
	{
		System.out.print("DANH SACH VE CAP TREO: \n");
		for(int i=0; i<count;i++)
		{
			System.out.print("Ve Cap Treo Thu "+(i+1)+"\n");
			System.out.print(VCT[i].Output());
			System.out.print("\n");
		}
	}
	public void SearchVe()
	{
		Scanner in = new Scanner(System.in);
		System.out.print("Nhap Ngay Di Can Tim: :");
		String tmp; tmp=in.next();
		tmp.toLowerCase();
		for(int i=0;i<count;i++)
		{
			if(VCT[i].NgayDi.matches(tmp))
			{	
				System.out.print(VCT[i].Output());
	            System.out.print("\n");
			}
		}
	}
	
}
