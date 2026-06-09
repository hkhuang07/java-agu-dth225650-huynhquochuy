package HangHoa;
import java.util.*;
public class Internation extends HangHoa 
{
	private String QuocTich;
	public String getQuocTich() {
		return QuocTich;
	}
	public void setQuocTich(String quocTich) {
		QuocTich = quocTich;
	}
	public Internation() {
		super();
	}
	public Internation(String mS, String ten, float donGia, int soLuong, double thanhTien, Scanner in,
			String quocTich) {
		super(mS, ten, donGia, soLuong, thanhTien, in);
		QuocTich = quocTich;
	}
	public void Input()
	{
		super.Input();
		System.out.print("Nhap Quoc Tich: "); QuocTich=in.next();
	}
	public String Output()
	{
		return "Hang Hoa Nuoc Ngoai \nMa So: "+this.MS+"\nTen Hang: "+this.Ten+"\nSo Luong: "+this.SoLuong+"\nDon Gia: "+this.DonGia+"\nThanhTien: "+this.ThanhTien+"Quoc Gia SX: "+this.QuocTich+"\n";		
	}
	public double ThanhTien()
	{
		double tt;
		tt=this.getSoLuong()*this.DonGia;
		this.setThanhTien(tt);
		return ThanhTien;
	}
}
