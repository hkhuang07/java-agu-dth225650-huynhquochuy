package Buoi07.Bai01;

public class TestTheNganHang 
{
	public static void main(String[] args)
	{	
		SoTietKiem h1 = new SoTietKiem("HK1",200,(float)0.1,30);
		System.out.println("Tien Lai ="+h1.TinhTienLai());
		TheATM h2 = new TheATM("HK2",100,(float)0.2,60);
		System.out.println("Gia ban hang khuyen mai ="+h2.TinhTienLai());
	}
}
