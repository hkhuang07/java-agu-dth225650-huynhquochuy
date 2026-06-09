package HangHoa;
import java.util.*;
public class Locate extends HangHoa
{
	private int LoaiHang;
	private String Diachi;
	public int getLoaiHang() {
		return LoaiHang;
	}
	public void setLoaiHang(int loaiHang) {
		LoaiHang = loaiHang;
	}
	public String getDiachi() {
		return Diachi;
	}
	public void setDiachi(String diachi) {
		Diachi = diachi;
	}
	public Locate() {
		super();
	}
	public Locate(String mS, String ten, float donGia, int soLuong, double thanhTien, Scanner in, int loaiHang,
			String diachi) {
		super(mS, ten, donGia, soLuong, thanhTien, in);
		LoaiHang = loaiHang;
		Diachi = diachi;
	}
	public void Input()
	{
		super.Input();
		System.out.print("Nhap Loai Hang :\n1.Hang Loai 1 \n2.Hang Loai 2\n3.Hang Loai 3: "); LoaiHang=in.nextInt();
		System.out.print("Nhap Dia Chi: "); Diachi=in.next();
	}
	public String Output()
	{
		String tmp;
		if(LoaiHang==1)
		{
			tmp="Hang Loai 1";
		}
		else if(LoaiHang==2)
		{
			tmp="Hang Loai 2";
		}
		else 
		{
			tmp="Hang Loai 3";
		}
		return "Hang Hoa Noi Dia: \nMa So: "+this.MS+"\nTen Hang: "+this.Ten+"Loai Hang: "+tmp+"\nSo Luong: "+this.SoLuong+"\nDon Gia: "+this.DonGia+"\nThanhTien: "+this.ThanhTien+"\n";		
	}
	public double ThanhTien()
	{
		double tt;
		if(this.getLoaiHang()==1)
		{
			tt=this.getSoLuong()*this.getDonGia()*(float)50/100;
		}
		else if(this.getLoaiHang()==2)
		{
			tt=this.getSoLuong()*this.getDonGia()*(float)25/100;
		}
		else
		{
			tt=this.getSoLuong()*this.getDonGia()*(float)10/100;
		}
		this.setThanhTien(tt);
		return this.ThanhTien;
	}
	
	
}
