package Buoi08.Bai01;

public class GiaoDichTienTe extends GiaoDich
{
	private float TiGia;
	private int LoaiTienTe;
	
	public GiaoDichTienTe()
	{
		super();
		this.TiGia=0;
		this.LoaiTienTe=0;
	}
	public GiaoDichTienTe(int ma, int sl, String ngay, double dgia, double ttien, float tiGia, int loaiTienTe) {
		super(ma, sl, ngay, dgia, ttien);
		TiGia = tiGia;
		LoaiTienTe = loaiTienTe;
	}

	public float getTiGia() {
		return TiGia;
	}

	public void setTiGia(float tiGia) {
		TiGia = tiGia;
	}

	public int getLoaiTienTe() {
		return LoaiTienTe;
	}

	public void setLoaiTienTe(int loaiTienTe) {
		LoaiTienTe = loaiTienTe;
	}
	public void nhap()
	{
		super.nhap();
		System.out.print("Ti Gia: ");
		TiGia=in.nextFloat();
		System.out.println("Loai Tien Te: ");
		
		LoaiTienTe=in.nextInt();
	}
	public double TTien()
	{
		if(LoaiTienTe==1)
			return this.ThanhTien*this.DonGia*this.SoLuong;
		else
			return this.ThanhTien*this.DonGia*this.SoLuong*this.TiGia;
	}
	public String toString()
	{
		String temp;
		if(LoaiTienTe==1)
			temp="VND";
		else if (LoaiTienTe==2)
			temp="USD";
		else
			temp="EURO";
		return "Giao dich Tien Te: "+ super.toString() + "' Ti Gia: " + TiGia + ", Loai Tien Te: "+ temp +", ThanhTien: " + ThanhTien+"]";
	}	
}
