package Buoi07.Bai01;

public  class SoTietKiem extends TheNganHang
{
	private int KyHan;

	public int getKyHan() {
		return KyHan;
	}

	public void setKyHan(int kyHan) {
		KyHan = kyHan;
	}

	public SoTietKiem(int kyHan) 
	{
		super();
	}
	
	
	public SoTietKiem(String maThe, float soTien, float laiSuat, int kyHan) 
	{
	super(maThe, soTien, laiSuat);
		KyHan = kyHan;
	}

	public float TinhTienLai()
	{
		float tienlai=this.getSoTien()*((this.getLaiSuat()/12*100))*this.getKyHan();
		return tienlai;
	}
	
	
	
	
}

