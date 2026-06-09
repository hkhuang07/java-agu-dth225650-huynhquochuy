package Buoi10.Bai01;

import java.util.Scanner;

public class KhachHang 
{
	protected String MS;
	protected String Hoten;
	protected String DiaChi;
	protected int Soluong;
	protected float DonGia;
	protected float ThanhTien;
	Scanner in=new Scanner(System.in);
	public String getMS() {
		return MS;
	}
	public void setMS(String mS) {
		MS = mS;
	}
	public String getHoten() {
		return Hoten;
	}
	public void setHoten(String hoten) {
		Hoten = hoten;
	}
	public String getDiaChi() {
		return DiaChi;
	}
	public void setDiaChi(String diaChi) {
		DiaChi = diaChi;
	}
	public int getSoluong() {
		return Soluong;
	}
	public void setSoluong(int soluong) {
		Soluong = soluong;
	}
	public float getDonGia() {
		return DonGia;
	}
	public void setDonGia(float donGia) {
		DonGia = donGia;
	}
	public float getThanhTien() {
		return ThanhTien;
	}
	public void setThanhTien(float thanhTien) {
		ThanhTien = thanhTien;
	}
	public KhachHang() {
		super();
	}
	public KhachHang(String mS, String hoten, String diaChi, int soluong, float donGia, float thanhTien, Scanner in) {
		super();
		MS = mS;
		Hoten = hoten;
		DiaChi = diaChi;
		Soluong = soluong;
		DonGia = donGia;
		ThanhTien = thanhTien;
		this.in = in;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: \n");
		MS=in.nextLine();
		System.out.print("Nhap Ho Ten Khach Hang: \n");
		Hoten=in.nextLine();
		System.out.print("Nhap Dia Chi Khach Hang: \n");
		DiaChi=in.nextLine();
		System.out.print("Nhap So Luong San Pham: \n");
		Soluong=in.nextInt();
		System.out.print("Nhap Don Gia San Pham: \n");
		DonGia=in.nextFloat();	
	}
	public String Output()
	{
		return (this.getMS()+" "+this.getHoten()+" "+this.getDiaChi()+" "+this.getDonGia()+" "+this.getSoluong()+" \n");
	}
}
