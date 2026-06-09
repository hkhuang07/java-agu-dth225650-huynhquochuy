package Buoi10.Bai02;
import java.util.*;
public class NhanVienBanHang extends NhanVien
{
	private int SoXeBan;
	
	public int getSoXeBan() {
		return SoXeBan;
	}

	public void setSoXeBan(int soXeBan) {
		SoXeBan = soXeBan;
	}
	
	public NhanVienBanHang() {
		super();
	}

	
	public NhanVienBanHang(String mS, String hoTen, String email, String sDT, int tuoi, float lCB, Scanner in, int soXeBan)
	{
		super(mS, hoTen, email, sDT, tuoi, lCB, in);
		SoXeBan = soXeBan;
	}
	
	public void Input()
	{
		super.Input();
		System.out.print(" Nhap So Xe Ban Duoc: ");
		SoXeBan=in.nextInt();
	}
	
	public String Output()
	{
		double tt = this.getLCB()*this.getSoXeBan()*500.000;
		return "Ma So: "+MS+"\nHo Ten: "+HoTen+"\nTuoi: "+Tuoi+"\nEmail: "+Email+"\nSo Dien Thoai: "+SDT+"\nLuong: "+tt+"\n";
	}
	
	/*public double TinhLuong()
	{
		double Luong = this.getLCB()*this.getSoXeBan()*500.000;
		return Luong;
	}
	*/
}
