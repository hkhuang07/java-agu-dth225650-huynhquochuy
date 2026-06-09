package Buoi06.Bai01;

import java.util.Scanner;

public abstract class HangHoa 
{
	private String MaSo;
	private String TenHang;
	private float DonGia;
	
	public String getMaSo() {
		return MaSo;
	}
	public void setMaSo(String maSo) {
		MaSo = maSo;
	}
	public String getTenHang() {
		return TenHang;
	}
	public void setTenHang(String tenHang) {
		TenHang = tenHang;
	}
	public float getDonGia() {
		return DonGia;
	}
	public void setDonGia(float donGia) {
		DonGia = donGia;
	}
	public HangHoa()
	{
		super();
	}
	
	public HangHoa(String maSo, String tenHang, float donGia)
	{
		super();
		MaSo = maSo;
		TenHang = tenHang;
		DonGia = donGia;
	}
	
	public abstract float TinhGiaBan();
	
}




	
