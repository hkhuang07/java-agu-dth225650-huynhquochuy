package Buoi06.Bai01;

public class HangKhuyenMai extends HangHoa
{
private float SoTienGiam;

public float getSoTienGiam() {
	return SoTienGiam;
}

public void setSoTienGiam(float soTienGiam) {
	SoTienGiam = soTienGiam;
}

public HangKhuyenMai()
{
	super();
}

public HangKhuyenMai(String maSo, String tenHang, float donGia,float soTienGiam)
{
	super(maSo,tenHang,donGia);
	SoTienGiam = soTienGiam;
}
public float TinhGiaBan()
{
	float giaban=(float)(this.getDonGia()- this.getSoTienGiam());
	return giaban;
}

}
