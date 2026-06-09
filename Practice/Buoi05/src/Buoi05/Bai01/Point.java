package Buoi05.Bai01;
import java.util.*;
public class Point
{
	private String tenDiem;
	private double tungDo;
	private double hoanhDo;
	
	
	public String getTenDiem() {
		return tenDiem;
	}


	public void setTenDiem(String tenDiem) {
		this.tenDiem = tenDiem;
	}
	

	public double getTungDo() {
		return tungDo;
	}


	public void setTungDo(double tungDo) {
		this.tungDo = tungDo;
	}


	public double getHoanhDo() {
		return hoanhDo;
	}


	public void setHoanhDo(double hoanhDo) {
		this.hoanhDo = hoanhDo;
	}

	

	public Point() 
	{
		this.setTenDiem("A");
		this.setHoanhDo(0.0);
		this.setTungDo(0.0);
	}
	
	
	
	public Point( double tdo,double hdo)
	{
		this.setTenDiem("Noname");
		this.setHoanhDo(tdo);
		this.setTungDo(hdo);
	}
	public Point(String tend, double tdo, double hdo) {
		this.setTenDiem(tend);
		this.setHoanhDo(tdo);
		this.setTungDo(hdo);
	}
	public void nhapDiem()
	{
		String tend;
		double tdo, hdo;
		int num;
		Scanner n= new Scanner(System.in);
		System.out.println("Nhap ten diem: ");
		tend = n.nextLine();
		this.setTenDiem(tend);
		System.out.println("Hoanh do: ");
		hdo=n.nextDouble();
		this.setHoanhDo(hdo);
		
		System.out.println("Tung do: ");
		tdo=n.nextDouble();
		this.setTungDo(tdo);	
	}
	public void hienThi()
	{
		System.out.println("Point: "+this.getTenDiem()+" at ("+this.getHoanhDo()+","+this.getTungDo()+")");
	}
	public double khoangCach(Point p1,Point p2)
	{
		double d;
		d=(Math.sqrt((p1.hoanhDo-p2.hoanhDo)*(p1.hoanhDo-p2.hoanhDo)+(p1.tungDo-p2.tungDo)*(p1.tungDo-p2.tungDo)));
		return d;
	}

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Point p1 =new Point();
		p1.hienThi();
		Point p2 = new Point(2.5,8.9);
		p2.hienThi();
		Point p3 = new Point("D",2.5,8.9);
		p3.hienThi();
		Point p4 = new Point();
		p4.nhapDiem();
		p4.hienThi();
		System.out.print("Khoang cach giua hai diem la: "+p1.khoangCach(p3, p4));
	}

}
