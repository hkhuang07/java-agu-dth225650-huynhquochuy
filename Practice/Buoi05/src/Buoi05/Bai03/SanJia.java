package Buoi05.Bai03;
import java.util.*;
import java.lang.*;
public class SanJia 
{
	private float a;
	private float b;
	private float c;
	public float getA() {
		return a;
	}
	public void setA(float a) {
		this.a = a;
	}
	public float getB() {
		return b;
	}
	public void setB(float b) {
		this.b = b;
	}
	public float getC() {
		return c;
	}
	public void setC(float c) {
		this.c = c;
	}
	public SanJia() 
	{
		this.setA(3);
		this.setB(4);
		this.setC(6);
	}
	public SanJia(float a, float b, float c) 
	{
		this.setA(a);
		this.setB(b);
		this.setC(c);
	}
	public void Nhapcanh()
	{
		int a,b,c;
		int num;
		Scanner n = new Scanner(System.in);
		
		do {
			System.out.print("Nhap canh a cho tam giac");
			a=n.nextInt();
			this.setA(a);
		}while(a<0);
		
		do {
			System.out.print("Nhap canh b cho tam giac");
			b=n.nextInt();
			this.setB(b);
		}while(b<0);
		do {
			System.out.print("Nhap canh c cho tam giac");
			c=n.nextInt();
			this.setC(c);
		}while(c<0);
	}
	public void hienThi()
	{
		System.out.print("Tam giac co 3 canh la:"+this.getA()+" "+this.getB()+" "+this.getC()+"\n");
	}
	public float chuvi()
	{
		float cv;
		cv=this.a+this.b+this.c;
		return cv;
	}
	public double dientich()
	{
		double dt;
		double p=this.chuvi()/2;
		dt=Math.sqrt(p*(p-this.a)*(p-this.b)*(p-this.c));
		return dt;
	}
	public void checkTG() 
	{ 
		if( this.a<this.b+this.c && this.b<this.a+this.c && this.c<this.a+this.b ) 
		{ 
			if(this.a*this.a==this.b*this.b+this.c*this.c||this.b*this.b==this.a*this.a+this.c*this.c||this.c*this.c==this.a*this.a+this.b*this.b) 
			{ 
				System.out.print("Day la tam giac vuong");} 
			else if(this.a==this.b&&this.b==this.c) 
			{ 	System.out.print("Day la tam giac deu");} 
			else if(this.a==this.b||this.a==this.c||this.b==this.c) 
			{	System.out.print("Day la tam giac can");} 
			else if(this.a*this.a>this.b*this.b+this.c*this.c||this.b*this.b>this.a*this.a+this.c*this.c||this.c*this.c>this.a*this.a+this.b*this.b) 							
			{	System.out.print("Day la tam giac tu");} 
			else
			{	System.out.print("Day la tam giac nhon");} 
		}
		else 
			{
					System.out.print("Ba canh a, b, c khong phai la ba canh cua mot tam giac");	
			}
	}

	
	
	public static void main(String[] args)
	{	
		SanJia tg1 = new SanJia();
		tg1.hienThi();
		SanJia tg2 = new SanJia();
		tg2.Nhapcanh();
		tg2.hienThi();
		tg2.checkTG();
		System.out.print("\nCV cua TG la: "+tg2.chuvi()+"\n");
		System.out.print("\nDT cua TG la: "+tg2.dientich()+"\n");
	}	
	
	
	
}
