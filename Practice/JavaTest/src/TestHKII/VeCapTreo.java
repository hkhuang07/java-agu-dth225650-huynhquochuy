package TestHKII;
import java.util.*;
public class VeCapTreo 
{
	 protected String TenGa, NgayDi;
	 protected int MaSo;
	 protected float DonGia;
	Scanner in = new Scanner(System.in);
	public String getTenGa() {
		return TenGa;
	}
	public void setTenGa(String tenGa) {
		TenGa = tenGa;
	}
	public String getNgayDi() {
		return NgayDi;
	}
	public void setNgayDi(String ngayDi) {
		NgayDi = ngayDi;
	}
	public int getMaSo() {
		return MaSo;
	}
	public void setMaSo(int maSo) {
		MaSo = maSo;
	}
	public float getDonGia() {
		return DonGia;
	}
	public void setDonGia(float donGia) {
		DonGia = donGia;
	}
	public Scanner getIn() {
		return in;
	}
	public void setIn(Scanner in) {
		this.in = in;
	}
	public VeCapTreo() {
		super();
	}
	public VeCapTreo(String tenGa, String ngayDi, int maSo, float donGia, Scanner in)
	{
		super();
		TenGa = tenGa;
		NgayDi = ngayDi;
		MaSo = maSo;
		DonGia = donGia;
		this.in = in;
	}
	public void Input()
	{
		System.out.print("Nhap Ma so: "); MaSo =in.nextInt();
		System.out.print("Nhap Ten Ga: "); TenGa = in.next();
		System.out.print("Nhap Ngay Di: "); NgayDi =in.next();
		System.out.print("Nhap Don Gia: "); DonGia=in.nextFloat();
	}
	 public String Output()
	 {
		 return "\nMa So: "+this.getMaSo()+"\nTen Ga: "+this.getTenGa()+"\nNgay Di: "+this.getNgayDi()+"\nDon Gia: "+this.getDonGia()+"\n";
	 }
}
