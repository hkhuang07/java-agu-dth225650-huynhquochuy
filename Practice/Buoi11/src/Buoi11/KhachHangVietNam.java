package Buoi11;

public class KhachHangVietNam extends KhachHang
{
	private int LoaiKhachHang;
	private float DinhMuc;
	public int getLoaiKhachHang() {
		return LoaiKhachHang;
	}
	public void setLoaiKhachHang(int loaiKhachHang) {
		LoaiKhachHang = loaiKhachHang;
	}
	public float getDinhMuc() {
		return DinhMuc;
	}
	public void setDinhMuc(float dinhMuc) {
		DinhMuc = dinhMuc;
	}
	public KhachHangVietNam() 
	{
		this.MS="";
		this.Ten="";
		this.DiaChi="";
		this.SoLuong=0;
		this.DonGia=0;
		this.ThanhTien=0;
		this.LoaiKhachHang=0;
		this.DinhMuc=0;
	}
	public KhachHangVietNam(String mS, String ten, String diaChi, float soLuong, double donGia, float thanhTien,
			int loaiKhachHang, float dinhMuc) 
	{
		super(mS, ten, diaChi, soLuong, donGia, thanhTien);
		LoaiKhachHang = loaiKhachHang;
		DinhMuc = dinhMuc;
	}
	public void Input()
	{
		System.out.print("Nhap Ma So Khach Hang: "); MS=in.next();
		System.out.print("Nhap Ho Ten Khach Hang: ");Ten=in.next();
		System.out.print("Nhap Dia Chi Khach Hang: "); DiaChi=in.next();
		System.out.print("Nhap So Luong Kw Tieu Thu: "); SoLuong=in.nextFloat();
		System.out.print("Nhap Don Gia Cua Khach Hang: "); DonGia=in.nextDouble();	
		System.out.print("Nhap Loai Khach Hang: "); LoaiKhachHang=in.nextInt();
		System.out.print("Nhap Dinh Muc: "); DinhMuc=in.nextFloat();
		double tt;
		if(this.getSoLuong()<=DinhMuc)
			tt=this.getDonGia()*this.getSoLuong();
		else
			tt= (this.getDonGia()*this.getSoLuong()*this.getDinhMuc()*this.getDonGia()*(float)2.5)+(this.getSoLuong()-this.getDinhMuc());
		this.setThanhTien(tt);
	}
	
	public String Output()
	{
		String tmp="";
		if(LoaiKhachHang==1)
			tmp="Sinh Hoat";
		else if(LoaiKhachHang==2)
			tmp="Kinh Doanh";
		else
			tmp="San Xuat";
		return "Khach Hang Viet Nam: \n[Ma So: "+MS+"\nHo Ten: "+Ten+"\nDia Chi: "+DiaChi+"\nSo Luong: "+SoLuong+"\nDon Gia: "+DonGia+"\nLoai Khach Hang: "+tmp+"\nDinh Muc: "+DinhMuc+"\nThanh Tien: "+ThanhTien+" \n]";
	}
	
	
}
