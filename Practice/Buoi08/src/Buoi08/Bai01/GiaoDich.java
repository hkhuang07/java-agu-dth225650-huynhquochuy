package Buoi08.Bai01;
import java.util.*;
public class GiaoDich 
{
	protected int MaGD, SoLuong;
	protected String NgayGD;
	protected double DonGia,ThanhTien;
	Scanner in = new Scanner(System.in);
	
	protected GiaoDich()
	{
		this.MaGD=0;
		this.NgayGD="";
		this.DonGia=0;
		this.SoLuong=0;
		this.ThanhTien=0;
	}
	protected GiaoDich(int ma, int sl,String ngay, double dgia, double ttien)
	{
		super();
		this.MaGD = ma;
		this.SoLuong = sl;
		this.NgayGD = ngay;
		this.DonGia = dgia;
		this.ThanhTien = ttien;
	}
	public int getMaGD() {
		return MaGD;
	}
	public void setMaGD(int maGD) {
		MaGD = maGD;
	}
	public int getSoLuong() {
		return SoLuong;
	}
	public void setSoLuong(int soLuong) {
		SoLuong = soLuong;
	}
	public String getNgayGD() {
		return NgayGD;
	}
	public void setNgayGD(String ngayGD) {
		NgayGD = ngayGD;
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
	protected void nhap()
	{
		System.out.println("Ma Giao Dich: ");
		MaGD = in.nextInt();
		System.out.println("Ngay Giao Dich: ");
		NgayGD = in.next();
		System.out.println("Don Gia: ");
		DonGia = in.nextDouble();
		System.out.println("So Luong: ");
		SoLuong = in.nextInt();	
	}
	public String toString()
	{
		return " [MaGD= "+ MaGD +", SoLuong= "+SoLuong +", Ngay Giao Dich=" +NgayGD + ",DonGia= " +DonGia;
	}
	
}
