package HangHoa;
import java.util.*;
public class HangHoa
{
	protected String MS;
	protected String Ten;
	protected float DonGia;
	protected int SoLuong;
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
	public double getThanhTien() {
		return ThanhTien;
	}
	public void setThanhTien(double thanhTien) {
		ThanhTien = thanhTien;
	}
	public Scanner getIn() {
		return in;
	}
	public void setIn(Scanner in) {
		this.in = in;
	}
	
	public HangHoa() {
		super();
	}
	
	public HangHoa(String mS, String ten, float donGia, int soLuong, double thanhTien, Scanner in) {
		super();
		MS = mS;
		Ten = ten;
		DonGia = donGia;
		SoLuong = soLuong;
		ThanhTien = thanhTien;
		this.in = in;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So: "); MS=in.next();
		System.out.print("Nhap Ten Hang Hoa: "); Ten=in.next();
		System.out.print("Nhap So Luong: "); SoLuong=in.nextInt();
		System.out.print("Nhap Don Gia: "); DonGia=in.nextFloat();
	}
	public String Output()
	{
		return "Ma So: "+this.MS+"\nTen Hang: "+this.Ten+"\nSo Luong: "+this.SoLuong+"\nDon Gia: "+this.DonGia+"\n";
	}

	
}
