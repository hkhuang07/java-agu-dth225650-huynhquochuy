package Buoi10.Bai02;
import java.util.*;
public class ListNV 
{
	NhanVien NV[] = new NhanVien[100];
	public int i, count=0, sum1=0, sum2=0;
	public ListNV()
	{
		for(i=0;i<100;i++)
		{
			NV[i]= new NhanVien();
		}
	}
	
	public void addNV(int tmp)
	{
		if(count>100)
		{
			System.out.print("	Full List !!! \n");
		}
		else
		{
			if(tmp==1)
			{
				NV[count]=new NhanVienKyThuat();
				NhanVienKyThuat KT=new NhanVienKyThuat();
				NV[count]=KT;
				KT.Input();
				sum1++;
			}
			if(tmp==2)
			{
				NV[count] = new NhanVienBanHang();
				NhanVienBanHang BH = new NhanVienBanHang();
				NV[count]=BH;
				BH.Input();
				sum2++;
			}
			count++;
		}
	}
	public void Output()
	{
		System.out.print("-----DANH SACH NHAN VIEN-----\n");
		for(i=0;i<count;i++)
		{
			System.out.print("Nhan Vien Thu"+(i+1)+"\n");
			System.out.print(NV[i].Output());
			System.out.print("\n");
		}
	}
}
