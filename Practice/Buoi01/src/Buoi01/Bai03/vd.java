package Buoi01.Bai03;
import java.util.Scanner; 
public class vd 
{	
	public static void main (String[] arr)
	{	
		Scanner x = new Scanner(System.in);
		
		
		System.out.print("Nhap ma sinh vien : ");
		String masv=x.nextLine();
		System.out.print("Nhap ho ten : ");
		String hoten=x.nextLine();
		System.out.print("Nhap tuoi: ");
		byte tuoi=x.nextByte();
		System.out.print("Nhap nam sinh: ");
		int namsinh=x.nextInt();
		System.out.print("Nhap diem trung binh: ");
		double diemtb=x.nextDouble();
		
		
		System.out.println("Ma sinh vien: " + masv);
		System.out.println("Ho ten sinh vien: " + hoten);
		System.out.println("Tuoi sinh vien: " + tuoi);
		System.out.println("Nam sinh sinh vien: " + namsinh);
		System.out.println("Diem trung binh: " + diemtb);
	}	
}