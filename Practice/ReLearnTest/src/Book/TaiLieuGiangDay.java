package Book;

import java.util.Scanner;

public class TaiLieuGiangDay extends Sach
{
	private String ChuyenNganh;
	private float Phi;
	public String getChuyenNganh() {
		return ChuyenNganh;
	}
	public void setChuyenNganh(String chuyenNganh) {
		ChuyenNganh = chuyenNganh;
	}
	public float getPhi() {
		return Phi;
	}
	public void setPhi(float phi) {
		Phi = phi;
	}
	public TaiLieuGiangDay() 
	{
		super();
	}
	public TaiLieuGiangDay(String tenSach, String ngayXuatBan, String tacGia, float giaBan, int soLuong, String chuyenNganh, float phi)
	{
		super(tenSach, ngayXuatBan, tacGia, giaBan, soLuong);
		ChuyenNganh = chuyenNganh;
		Phi = phi;
	}
	public float ThanhToan()
	{
		float bill;
		bill=this.getSoLuong()*this.getGiaBan()*this.getPhi();
		return bill;
	}
	public void InPut()
	{

		Scanner n = new Scanner(System.in);
		
		System.out.print("Nhap ten sach: ");
		this.TenSach=n.nextLine();
		System.out.print("Nhap ten tac gia: ");
		this.TacGia=n.nextLine();
		System.out.print("Nhap Chuyen Nganh: ");
		this.ChuyenNganh=n.nextLine();
		System.out.print("Nhap ngay xuat ban: ");
		this.NgayXuatBan=n.nextLine();
		System.out.print("Nhap so luong mua: ");
		this.SoLuong=n.nextInt();
		System.out.print("Nhap gia sach: ");
		this.GiaBan=n.nextFloat();
		System.out.print("Nhap Phi: ");
		this.Phi=n.nextFloat();
	}
	public void OutPut()
	{
		TaiLieuGiangDay tl =new TaiLieuGiangDay();
		System.out.print("Ten Sach: "+this.getTenSach()+"\tTen Tac Gia: "+this.getTacGia()+"\t"+this.ChuyenNganh+"\t"+this.NgayXuatBan+"\t"+this.getPhi()+"\t"+this.getGiaBan());
	}
}
