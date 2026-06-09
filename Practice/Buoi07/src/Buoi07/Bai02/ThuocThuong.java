package Buoi07.Bai02;
import java.util.*;
public class ThuocThuong extends Thuoc
{
	private boolean CoKeDon;

	public boolean isCoKeDon() {
		return CoKeDon;
	}
	public void setCoKeDon(boolean coKeDon) {
		CoKeDon = coKeDon;
	}
	public ThuocThuong() 
	{
		super();
	}
	public ThuocThuong(String tenThuoc, float donGia, int soLuong, boolean coKeDon) 
	{
		super(tenThuoc, donGia, soLuong);
		CoKeDon = coKeDon;
	}
	
	public float TinhTienThuoc()
	{	
		Scanner n= new Scanner(System.in);
		ThuocThuong g = new ThuocThuong();
		float tienthuoc=0;
		if(g.CoKeDon==true)
		{ tienthuoc = (this.getDonGia()+getDonGia()*(5/100))*this.getSoLuong();}
		else
		{
			tienthuoc=this.getDonGia()*this.getSoLuong();
		}
		return tienthuoc;
	}
	
}
