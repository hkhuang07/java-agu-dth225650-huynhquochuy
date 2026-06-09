package Buoi11;
import java.util.*;
public class KhachHang 
{
	protected String MS;
	protected String Ten;
	protected String DiaChi;
	protected float SoLuong;
	protected double DonGia;
	protected double ThanhTien;
	Scanner in = new Scanner(System.in);
	public String getMS() {
		return MS;
	}
	public void setMS(String mS) {
		MS = mS;
	}
	public String getTen() {
		return Ten;
	}
	public void setTen(String ten) {
		Ten = ten;
	}
	public String getDiaChi() {
		return DiaChi;
	}
	public void setDiaChi(String diaChi) {
		DiaChi = diaChi;
	}
	public float getSoLuong() {
		return SoLuong;
	}
	public void setSoLuong(float soLuong) {
		SoLuong = soLuong;
	}
	public double getDonGia() {
		return DonGia;
	}
	public void setDonGia(double donGia) {
		DonGia = donGia;
	}
	public double getThanhTien() {
		return ThanhTien;
	}
	public void setThanhTien(double thanhTien) {
		ThanhTien = thanhTien;
	}
	public KhachHang() 
	{
		this.MS="";
		this.Ten="";
		this.DiaChi="";
		this.SoLuong=0;
		this.DonGia=0;
		this.ThanhTien=0;
	}
	public KhachHang(String mS, String ten, String diaChi, float soLuong, double donGia, float thanhTien) 
	{
		super();
		MS = mS;
		Ten = ten;
		DiaChi = diaChi;
		SoLuong = soLuong;
		DonGia = donGia;
		ThanhTien = thanhTien;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: "); MS=in.next();
		System.out.print("Nhap Ho Ten Khach Hang: ");Ten=in.next();
		System.out.print("Nhap Dia Chi Khach Hang: "); DiaChi=in.next();
		System.out.print("Nhap So Luong Kw Tieu Thu: "); SoLuong=in.nextFloat();
		System.out.print("Nhap Don Gia Cua Khach Hang: "); DonGia=in.nextDouble();	
	}
	public String Output()
	{
		return "[Ma So: "+MS+" Ho Ten: "+Ten+" Dia Chi: "+DiaChi+"So Luong: "+SoLuong+"Don Gia: "+DonGia+" \n]";
	}
}

