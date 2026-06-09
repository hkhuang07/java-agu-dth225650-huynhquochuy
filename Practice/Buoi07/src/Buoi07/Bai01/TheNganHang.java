package Buoi07.Bai01;
import java.util.*;

public abstract class TheNganHang
{
	private String MaThe;
	private float SoTien;
	private float LaiSuat;
	public String getMaThe() {
		return MaThe;
	}
	public void setMaThe(String maThe) {
		MaThe = maThe;
	}
	public float getSoTien() {
		return SoTien;
	}
	public void setSoTien(float soTien) {
		SoTien = soTien;
	}
	public float getLaiSuat() {
		return LaiSuat;
	}
	public void setLaiSuat(float laiSuat) {
		LaiSuat = laiSuat;
	}
	
	public TheNganHang()
	{
		super();
	}
	public TheNganHang(String maThe, float soTien, float laiSuat) {
		super();
		MaThe = maThe;
		SoTien = soTien;
		LaiSuat = laiSuat;
	}
	
	public void Input()
	{	
		Scanner n= new Scanner(System.in);
		System.out.print("Nhap ma the: \n");
		this.MaThe =n.nextLine();
		System.out.println("Nhap so tien: ");
		this.SoTien=n.nextFloat();
		System.out.println("Nhap lai suat: ");
		this.LaiSuat=n.nextFloat();	
	}
	public void Output()
	{
		System.out.print("Ma the: "+this.getMaThe()+"So tien: "+this.getSoTien()+"Lai Suat: "+this.getLaiSuat());
	}
	public abstract float TinhTienLai();
	
}
