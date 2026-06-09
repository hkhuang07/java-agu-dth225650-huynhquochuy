package Buoi07.Bai02;

public class ThuocBaoHiem extends Thuoc
{
	private int TiLeGiam;

	public int getTiLeGiam() {
		return TiLeGiam;
	}

	public void setTiLeGiam(int tiLeGiam) {
		TiLeGiam = tiLeGiam;
	}

	public ThuocBaoHiem() {
		super();
	}

	public ThuocBaoHiem(String tenThuoc, float donGia, int soLuong, int tiLeGiam) {
		super(tenThuoc, donGia, soLuong);
		TiLeGiam = tiLeGiam;
	}
	public float TinhTienThuoc()
	{
		float tienthuoc=this.getDonGia()*this.getSoLuong()*this.getTiLeGiam();
		return tienthuoc;
	}
	
}
