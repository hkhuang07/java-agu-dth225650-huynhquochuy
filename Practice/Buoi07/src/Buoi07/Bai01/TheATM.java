package Buoi07.Bai01;

public class TheATM extends TheNganHang
{
	private int SoNgayGui;
	
	
	public int getSoNgayGui()
	{
		return SoNgayGui;
	}
	public void setSoNgayGui(int soNgayGui) {
		SoNgayGui = soNgayGui;
	}
	public TheATM()
	{
		super();
	}
	public TheATM(String maThe, float soTien, float laiSuat, int soNgayGui) 
	{
		super(maThe, soTien, laiSuat);
		SoNgayGui = soNgayGui;
	}
	public float TinhTienLai()
	{
		float tienlai=this.getSoTien()*((this.getLaiSuat()/360*100))*this.getSoNgayGui();
		return tienlai;
	}
}
