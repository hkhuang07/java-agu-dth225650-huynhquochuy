package Buoi9;
import java.util.Scanner;
public class ThiSinhChuyenLy extends ThiSinh
{
	private static Object diemly;
	private float Diemly;
	
	public float getDiemly() {
		return Diemly;
	}
	
	public void setDiemly(float diemly) {
		Diemly = diemly;
	}
	public ThiSinhChuyenLy()
	{
		super();
		this.Diemly=0;
	}
	
	public ThiSinhChuyenLy(String sBD,String hoten,String namsinh,String diachi,float diemvan,float diemtoan,float diemanh)
	{
		super();
		this.Diemly=Diemly;
	}
	
	public void Nhap(){
		
		Scanner in = new Scanner(System.in);
		super.Nhap();
		System.out.println("Diem ly:");
		Diemly=in.nextFloat();
	}
	public float Tinhdiem(){
		return super.Tinhdiem()+(this.getDiemly()*2);
	}
	public String Xuat()
	{
		return super.Xuat()+"\tDiem ly:"+Diemly+"\tTong diem:"+Tinhdiem();
	}

}
