package Buoi12;

import java.util.Scanner;

public class GiaoDichDat extends NhaDat
{
	private String LoaiDat;

	public String getLoaiDat() {
		return LoaiDat;
	}

	public void setLoaiDat(String loaiDat) {
		LoaiDat = loaiDat;
	}

	public GiaoDichDat() {
		super();
	}

	public GiaoDichDat(String maGD, String namGD, float donGia, float dienTich, Scanner in, String loaiDat) {
		super(maGD, namGD, donGia, dienTich, in);
		LoaiDat = loaiDat;
	}
	public void Input()
	{
		System.out.print("Nhap Ma Giao Dich: \n"); MaGD=in.next();
		System.out.print("Nhap Nam Giao Dich: \n"); NamGD=in.next();
		System.out.print("Nhap Don Gia: \n"); DonGia=in.nextFloat();
		System.out.print("Nhap Loai Dat: \n"); LoaiDat=in.next();
	}
	public double TinhTien()
	{
		double tt;
		if(LoaiDat=="A")
			tt=super.TinhTien()*1.5;
		else
			tt=super.TinhTien();
		return tt;
	}
	public String Output()
	{
		return ("Giao Dich Dat: "+super.Output()+"Loai Dat: 1.A   2.B   3.C "+LoaiDat+"\nThanh Tien: "+TinhTien());
	}
}
