package Buoi10.Bai01;

import java.util.Scanner;

public class KhachHangNuocNgoai extends KhachHang
{
	private String QuocTich;

	public String getQuocTich() {
		return QuocTich;
	}

	public void setQuocTich(String quocTich) {
		QuocTich = quocTich;
	}

	public KhachHangNuocNgoai() {
		super();
	}

	public KhachHangNuocNgoai(String mS, String hoten, String diaChi, int soluong, float donGia, float thanhTien,
			Scanner in, String quocTich) {
		super(mS, hoten, diaChi, soluong, donGia, thanhTien, in);
		QuocTich = quocTich;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: \n");
		MS=in.nextLine();
		System.out.print("Nhap Ho Ten Khach Hang: \n");
		Hoten=in.nextLine();
		System.out.print("Nhap Dia Chi Khach Hang: \n");
		DiaChi=in.nextLine();
		System.out.print("Nhap Quoc Tich: \n");
		QuocTich=in.nextLine();
		System.out.print("Nhap So Luong San Pham: \n");
		Soluong=in.nextInt();
		System.out.print("Nhap Don Gia San Pham: \n");
		DonGia=in.nextFloat();	
	}
	public String Output()
	{
		KhachHangNuocNgoai NN = new KhachHangNuocNgoai();
		return ("Ma So: "+this.getMS()+" Ho Ten: "+this.getHoten()+" Quoc Tich "+this.getQuocTich()+"Dia Chi: "+this.getDiaChi()+" Don Gia: "+this.getDonGia()+"\nSo Luong: "+this.getSoluong()+"  Thanh Tien: "+NN.ThanhTien+" \n");
	}
	public float ThanhTien()
	{
		this.ThanhTien=this.Soluong*this.DonGia;
		return this.ThanhTien;
	}
}
