package Buoi07.Bai02;

public class TestThuoc 
{
	public static void main(String[] args)
	{	
		ThuocThuong h1 = new ThuocThuong("TT",15000,3,true);
		System.out.println("Gia ban thuoc thuong ="+h1.TinhTienThuoc());
		ThuocBaoHiem h2 = new ThuocBaoHiem("TBH",10000,4,5);
		System.out.println("Gia ban thuoc bao hiem ="+h2.TinhTienThuoc());
	}
}

