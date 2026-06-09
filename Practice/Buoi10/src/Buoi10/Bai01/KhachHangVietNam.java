package Buoi10.Bai01;

import java.util.Scanner;

public class KhachHangVietNam  extends KhachHang
{
	private String LoaiKhach;
	private int DinhMuc;
	Scanner in = new Scanner(System.in);
	public String getLoaiKhach() {
		return LoaiKhach;
	}
	public void setLoaiKhach(String loaiKhach) {
		LoaiKhach = loaiKhach;
	}
	public int getDinhMuc() {
		return DinhMuc;
	}
	public void setDinhMuc(int dinhMuc) {
		DinhMuc = dinhMuc;
	}
	public KhachHangVietNam() {
		super();
	}
	public KhachHangVietNam(String mS, String hoten, String diaChi, int soluong, float donGia, float thanhTien,
			Scanner in, String loaiKhach, int dinhMuc) {
		super(mS, hoten, diaChi, soluong, donGia, thanhTien, in);
		LoaiKhach = loaiKhach;
		DinhMuc = dinhMuc;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: \n");
		MS=in.nextLine();
		System.out.print("Nhap Ho Ten Khach Hang: \n");
		Hoten=in.nextLine();
		System.out.print("Nhap Dia Chi Khach Hang: \n");
		DiaChi=in.nextLine();
		System.out.print("Nhap Loai Khach Hang: 1.Sinh hoat 2. Kinh doanh 3. San Xuat \n");
		LoaiKhach=in.nextLine();
		System.out.print("Nhap So Luong San Pham: \n");
		Soluong=in.nextInt();
		System.out.print("Nhap Dinh Muc: \n");
		DinhMuc=in.nextInt();
		System.out.print("Nhap Don Gia San Pham: \n");
		DonGia=in.nextFloat();	
	}
	public String Output()
	{	
		KhachHangVietNam VN = new KhachHangVietNam();
		return ("Ma So: "+this.getMS()+" Ho Ten: "+this.getHoten()+"Loai Khach: "+this.getLoaiKhach()+" Dia Chi "+this.getDiaChi()+"Don Gia: "+this.getDonGia()+"\nSo Luong: "+this.getSoluong()+"Gia Dinh Muc "+this.getDinhMuc()+"  Thanh Tien:  "+VN.ThanhTien+" \n");
	}
	
	public float ThanhTien()
	{
		if(this.Soluong<=this.DinhMuc)
		{
			this.ThanhTien=this.Soluong*this.DonGia;
		}
		else
		{
			this.ThanhTien=this.Soluong*this.DonGia*this.DinhMuc+(this.DinhMuc-this.Soluong);
		}
		return this.ThanhTien;
	}
	
}
