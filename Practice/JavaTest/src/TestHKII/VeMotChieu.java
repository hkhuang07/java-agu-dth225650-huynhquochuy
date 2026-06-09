package TestHKII;

import java.util.Scanner;

public class VeMotChieu extends VeCapTreo
{
	private int ChieuDi;

	public int getChieuDi() {
		return ChieuDi;
	}

	public void setChieuDi(int chieuDi) {
		ChieuDi = chieuDi;
	}

	public VeMotChieu() {
		super();
	}

	public VeMotChieu(String tenGa, String ngayDi, int maSo, float donGia, Scanner in, int chieuDi) 
	{
		super(tenGa, ngayDi, maSo, donGia, in);
		ChieuDi = chieuDi;
	}
	public void Input()
	{	
		System.out.print("VE MOT CHIEU:\n");
		super.Input();
		System.out.print("Nhap Chieu Di: 1.Len 2.Xuong\n");
		ChieuDi=in.nextInt();
	}
	public String Output()
	{	String tmp;
		if(ChieuDi==1)
			tmp="Len";
		else
			tmp="Xuong";
		double tt;
		if(ChieuDi==1)
			tt=this.getDonGia()*10/100;
		else
			tt=this.getDonGia();
		return "Ve Mot Chieu: "+super.Output()+"Chieu Di: "+tmp+"\nThanh Tien: "+tt+"\n";
	}
	
}
