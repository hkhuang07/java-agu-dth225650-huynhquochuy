package Buoi06.Bai01;

public class TestHangHoa
{
	public static void main(String[] args)
	{
		HangThuong h1 = new HangThuong("HT00189","Bot Giat",20000,(float)1);
		System.out.println("Gia ban hang thuong ="+h1.TinhGiaBan());
		HangKhuyenMai h2 = new HangKhuyenMai("HKM00123","Viet chi",8000,500);
		System.out.println("Gia ban hang khuyen mai ="+h2.TinhGiaBan());
	}
}
