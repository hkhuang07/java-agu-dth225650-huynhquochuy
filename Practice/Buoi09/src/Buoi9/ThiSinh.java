package Buoi9;
import java.util.Scanner;
public class ThiSinh 
{
	protected String SBD;
	protected String Hoten;
	protected String Namsinh;
	protected String Diachi;
	protected float Diemvan;
	protected float Diemtoan;
	protected float Diemanh;
	public String getSBD() {
		return SBD;
	}
	public void setSBD(String sBD) {
		SBD = sBD;
	}
	public String getHoten() {
		return Hoten;
	}
	public void setHoten(String hoten) {
		Hoten = hoten;
	}
	public String getNamsinh() {
		return Namsinh;
	}
	public void setNamsinh(String namsinh) {
		Namsinh = namsinh;
	}
	public String getDiachi() {
		return Diachi;
	}
	public void setDiachi(String diachi) {
		Diachi = diachi;
	}
	public float getDiemvan() {
		return Diemvan;
	}
	public void setDiemvan(float diemvan) {
		Diemvan = diemvan;
	}
	public float getDiemtoan() {
		return Diemtoan;
	}
	public void setDiemtoan(float diemtoan) {
		Diemtoan = diemtoan;
	}
	public float getDiemanh() {
		return Diemanh;
	}
	public void setDiemanh(float diemanh) {
		Diemanh = diemanh;
	}
	public ThiSinh(String sBD, String hoten, String namsinh, String diachi,
			float diemvan, float diemtoan, float diemanh) {
		super();
		SBD = sBD;
		Hoten = hoten;
		Namsinh = namsinh;
		Diachi = diachi;
		Diemvan = diemvan;
		Diemtoan = diemtoan;
		Diemanh = diemanh;
	}
	protected ThiSinh(){
		this.SBD="";
		this.Diemanh=0;
		this.Hoten="";
		this.Diemtoan=0;
		this.Namsinh="";
		this.Diemvan=0;
	}
	protected void Nhap(){
		Scanner in = new Scanner(System.in);
		System.out.println("SBD:");
		SBD=in.nextLine();
		System.out.println("Ho ten:");
		Hoten=in.nextLine();
		System.out.println("Nam sinh:");
		Namsinh=in.nextLine();
		System.out.println("Dia chi:");
		Diachi=in.nextLine();
		System.out.println("Diem van:");
		Diemvan=in.nextFloat();
		System.out.println("Diem toan:");
		Diemtoan=in.nextFloat();
		System.out.println("Diem anh:");
		Diemanh=in.nextFloat();
	}
	public String Xuat()
	{
		return("SBD="+SBD+"\tHo ten:"+Hoten+"\tNam sinh:"+Namsinh+"\tDia chi:"+Diachi+"\tDiem van:"+Diemvan+"\tDiem toan:"+Diemtoan+"\tDiem anh:"+Diemanh);
	}
	public float Tinhdiem()
	{
	   return this.Diemvan+this.Diemtoan+this.Diemanh;	
	}
	
}
