package Buoi06.Bai01;

public class HangThuong  extends HangHoa
{
	private float VAT;
	public void setVAT(float vat) {
		VAT=vat;
	}
	public float getVAT() {
		return VAT;
	}
	public HangThuong() 
	{
		super();
	}
	public HangThuong(String m_so, String t_hang, float d_gia, float vat) 
	{
		super(m_so,t_hang,d_gia);
		VAT = vat;
	}
	public float TinhGiaBan()
	{
		float giaban= this.getDonGia()*this.getVAT()+this.getDonGia();
		return giaban;
	}
	
}
