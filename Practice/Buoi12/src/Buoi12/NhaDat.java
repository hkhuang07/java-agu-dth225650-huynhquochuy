package Buoi12;
import java.util.*; 
class NhaDat 
{
	protected String MaGD;
	protected String NamGD;
	protected float DonGia, DienTich;
	Scanner in = new Scanner(System.in);
	
	public String getMaGD() {
		return MaGD;
	}
	public void setMaGD(String maGD) {
		MaGD = maGD;
	}
	public String getNamGD() {
		return NamGD;
	}
	public void setNamGD(String namGD) {
		NamGD = namGD;
	}
	public float getDonGia() {
		return DonGia;
	}
	public void setDonGia(float donGia) {
		DonGia = donGia;
	}
	public float getDienTich() {
		return DienTich;
	}
	public void setDienTich(float dienTich) {
		DienTich = dienTich;
	}
	public Scanner getIn() {
		return in;
	}
	public void setIn(Scanner in) {
		this.in = in;
	}
	
	public NhaDat() {
		super();
	}
	
	public NhaDat(String maGD, String namGD, float donGia, float dienTich, Scanner in) {
		super();
		MaGD = maGD;
		NamGD = namGD;
		DonGia = donGia;
		DienTich = dienTich;
		this.in = in;
	}
	public void Input()
	{
		System.out.print("Nhap Ma Giao Dich: \n"); MaGD=in.next();
		System.out.print("Nhap Nam Giao Dich: \n"); NamGD=in.next();
		System.out.print("Nh Nhap Don Gia: \n"); DonGia=in.nextFloat();
	}
	public String Output()
	{
		return ("Ma GD: "+this.MaGD+"\nNam GD: "+this.NamGD+"\nDon Gia: "+this.DonGia+"\n");
	}
	public double TinhTien()
	{
		return this.getDienTich()*this.getDonGia();
	}
}
