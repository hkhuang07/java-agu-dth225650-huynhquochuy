package Buoi07.Bai02;

import java.util.Scanner;

public class Thuoc 
{
	private String TenThuoc;
	private float DonGia;
	private int SoLuong;
	public String getTenThuoc() {
		return TenThuoc;
	}
	public void setTenThuoc(String tenThuoc) {
		TenThuoc = tenThuoc;
	}
	public float getDonGia() {
		return DonGia;
	}
	public void setDonGia(float donGia) {
		DonGia = donGia;
	}
	public int getSoLuong() {
		return SoLuong;
	}
	public void setSoLuong(int soLuong) {
		SoLuong = soLuong;
	}
	
	
	public Thuoc() 
	{
		super();
	}
	public Thuoc(String tenThuoc, float donGia, int soLuong) {
		super();
		TenThuoc = tenThuoc;
		DonGia = donGia;
		SoLuong = soLuong;
	}
	public void Input()
	{	
		Scanner n= new Scanner(System.in);
		System.out.print("Nhap ten thuoc: ");
		this.TenThuoc =n.nextLine();
		System.out.print("Nhap don gia: ");
		this.DonGia=n.nextFloat();
		System.out.print("Nhap so luong: ");
		this.SoLuong=n.nextInt();	
	}
	public void Output()
	{
		System.out.print("\nTen Thuoc: "+this.getTenThuoc()+"\nDon Gia: "+this.getDonGia()+"\nSo Luong: "+this.getSoLuong());
	}
	public float TinhTienThuoc()
	{
		float tienthuoc=this.getDonGia()*this.getSoLuong();
		return tienthuoc;
	}
	public static void main(String[] agrs)
	{
		Thuoc t = new Thuoc();
		t.Input();
		t.Output();
		System.out.print("\nTien thuoc :"+t.TinhTienThuoc());
	}
	
}
