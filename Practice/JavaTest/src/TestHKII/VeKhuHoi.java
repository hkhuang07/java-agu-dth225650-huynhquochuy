package TestHKII;

import java.util.Scanner;

public class VeKhuHoi extends VeCapTreo
{
	private String NgayVe;

	public String getNgayVe() {
		return NgayVe;
	}

	public void setNgayVe(String ngayVe) {
		NgayVe = ngayVe;
	}

	public VeKhuHoi() {
		super();
	}

	public VeKhuHoi(String tenGa, String ngayDi, int maSo, float donGia, Scanner in, String ngayVe) 
	{
		super(tenGa, ngayDi, maSo, donGia, in);
		NgayVe = ngayVe;
	}
	public void Input()
	{	
		System.out.print("VE KHU HOI:\n");
		super.Input();
		System.out.print("Nhap Ngay Ve: ");NgayVe=in.next();
	}
	public String Output()
	{
		double tt;
		tt=this.getDonGia()*50/100;
		return "Ve Khu Hoi: "+super.Output()+"Ngay Ve: "+this.getNgayVe()+"\nThanh Tien: "+tt+"\n";
	}
}
