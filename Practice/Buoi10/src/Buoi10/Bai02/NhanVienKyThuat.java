package Buoi10.Bai02;

import java.util.Scanner;

public class NhanVienKyThuat extends NhanVien
{
	private float GioLamThem;

	public float getGioLamThem() {
		return GioLamThem;
	}

	public void setGioLamThem(float gioLamThem) {
		GioLamThem = gioLamThem;
	}

	public NhanVienKyThuat() {
		super();
	}

	public NhanVienKyThuat(String mS, String hoTen, String email, String sDT, int tuoi, float lCB, Scanner in, float gioLamThem) 
	{
		super(mS, hoTen, email, sDT, tuoi, lCB, in);
		GioLamThem = gioLamThem;
	}
	
	public void Input()
	{
		super.Input();
		System.out.print(" Nhap So Gio Lam Them: ");
		GioLamThem=in.nextFloat();
	}
	
	public String Output()
	{
		double tt=this.getGioLamThem()*this.getLCB()*200.000;
		return "Ma So: "+MS+"\nHo Ten: "+HoTen+"\nTuoi: "+Tuoi+"\nEmail: "+Email+"\nSo Dien Thoai: "+SDT+"\nLuong: "+tt+"\n";
	}
	
	/*public double Tinhluong()
	{
		double Luong=this.getGioLamThem()*this.getLCB()*200.000;
		return Luong;
		
	}
	*/

}
