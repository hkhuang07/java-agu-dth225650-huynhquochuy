package Buoi12;
import java.util.*;
public class GiaoDichNha extends NhaDat
{
	private String LoaiNha;

	public String getLoaiNha() {
		return LoaiNha;
	}

	public void setLoaiNha(String loaiNha) {
		LoaiNha = loaiNha;
	}
	
	public GiaoDichNha() {
		super();
	}

	public GiaoDichNha(String maGD, String namGD, float donGia, float dienTich, Scanner in, String loaiNha) {
		super(maGD, namGD, donGia, dienTich, in);
		LoaiNha = loaiNha;
	}
	public void Input()
	{
		super.Input();
		System.out.print("Nhap Loai Nha: \n"); LoaiNha=in.next();
	}
	public double ThanhTien()
	{
		double tt;
		LoaiNha.toLowerCase();
		if(LoaiNha.matches("Cao Cap"))
		{
			tt=super.TinhTien();
		}
		else
		{
			tt=super.TinhTien()*90/100;
		}
		return tt;
	}
	public String Output()
	{
		return ("Giao Dich Nha: \n"+super.Output()+"\nLoai Nha: "+LoaiNha+"Than Tien: "+ThanhTien());
	}

}
