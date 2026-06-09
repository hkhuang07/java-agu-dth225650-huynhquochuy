package Buoi11;

public class KhachHangNuocNgoai extends KhachHang
{
	private String QuocTich;

	public String getQuocTich() {
		return QuocTich;
	}

	public void setQuocTich(String quocTich) {
		QuocTich = quocTich;
	}

	public KhachHangNuocNgoai() 
	{
		this.MS="";
		this.Ten="";
		this.DiaChi="";
		this.SoLuong=0;
		this.DonGia=0;
		this.ThanhTien=0;
		this.QuocTich="";
	}

	public KhachHangNuocNgoai(String mS, String ten, String diaChi, float soLuong, double donGia, float thanhTien,String quocTich) 
	{
		super(mS, ten, diaChi, soLuong, donGia, thanhTien);
		QuocTich = quocTich;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: "); MS=in.next();
		System.out.print("Nhap Ho Ten Khach Hang: ");Ten=in.next();
		System.out.print("Nhap So Luong Kw Tieu Thu: "); SoLuong=in.nextFloat();
		System.out.print("Nhap Don Gia Cua Khach Hang: "); DonGia=in.nextDouble();	
		System.out.print("Nhap Quoc Tich Khach Hang: "); QuocTich=in.next();
		System.out.print("Nhap Dia Chi Khach Hang: "); DiaChi=in.next();
		
		double tt;
		tt=this.getDonGia()*this.getSoLuong();
		this.setThanhTien(tt);
	}
	
	public String Output()
	{
		return "Khach Hang Nuoc Ngoai: \nMa So: "+MS+"\nHo Ten: "+Ten+"\nQuoc Tich: "+QuocTich+"\nDia Chi: "+DiaChi+"\nSo Luong: "+SoLuong+"\nDon Gia: "+DonGia+"\nThanh Tien: "+ThanhTien+"\n";
	}

	
}
