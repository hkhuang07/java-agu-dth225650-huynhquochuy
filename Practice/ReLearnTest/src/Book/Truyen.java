package Book;

import java.util.Scanner;

public class Truyen extends Sach
{
	private String QuaTang;

	public String getQuaTang() {
		return QuaTang;
	}

	public void setQuaTang(String quaTang) {
		QuaTang = quaTang;
	}

	public Truyen() {
		super();
	}

	public Truyen(String tenSach, String ngayXuatBan, String tacGia, float giaBan, int soLuong, String quaTang) {
		super(tenSach, ngayXuatBan, tacGia, giaBan, soLuong);
		QuaTang = quaTang;
	}
	public void InPut()
	{

		Scanner n = new Scanner(System.in);
		
		System.out.print("Nhap ten sach: ");
		this.TenSach=n.nextLine();
		System.out.print("Nhap ten tac gia: ");
		this.TacGia=n.nextLine();
		System.out.print("Nhap ngay xuat ban: ");
		this.NgayXuatBan=n.nextLine();
		System.out.print("Nhap so luong mua: ");
		this.SoLuong=n.nextInt();
		System.out.print("Nhap gia sach: ");
		this.GiaBan=n.nextFloat();
		System.out.print("Nhap Qua Tang: ");
		this.QuaTang=n.nextLine();
	}
	public void OutPut()
	{
		TaiLieuGiangDay tl =new TaiLieuGiangDay();
		System.out.print("Ten Sach: "+this.getTenSach()+"\tTen Tac Gia: "+this.getTacGia()+"\t"+this.NgayXuatBan+"\t"+this.getQuaTang()+"\t"+this.getGiaBan());
	}
}
