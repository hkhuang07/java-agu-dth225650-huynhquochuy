package Book;
import java.util.*;
public class Sach
{
	protected String TenSach;
	protected String NgayXuatBan;
	protected String TacGia;
	protected float GiaBan;
	protected int SoLuong;
	//Getter & Setter
	public String getTenSach() {
		return TenSach;
	}
	public void setTenSach(String tenSach) {
		TenSach = tenSach;
	}
	public String getNgayXuatBan() {
		return NgayXuatBan;
	}
	public void setNgayXuatBan(String ngayXuatBan) {
		NgayXuatBan = ngayXuatBan;
	}
	public String getTacGia() {
		return TacGia;
	}
	public void setTacGia(String tacGia) {
		TacGia = tacGia;
	}
	public float getGiaBan() {
		return GiaBan;
	}
	public void setGiaBan(float giaBan) {
		GiaBan = giaBan;
	}
	public int getSoLuong() {
		return SoLuong;
	}
	public void setSoLuong(int soLuong) {
		SoLuong = soLuong;
	}
	//Phuong thuc khoi tao khong tham so
	public Sach() 
	{
		super();
	}
	//Phuong thuc khoi tao co tham so
	public Sach(String tenSach, String ngayXuatBan, String tacGia, float giaBan, int soLuong)
	{
		super();
		TenSach = tenSach;
		NgayXuatBan = ngayXuatBan;
		TacGia = tacGia;
		GiaBan = giaBan;
		SoLuong = soLuong;
	}

	public void Input()
	{
		Scanner n = new Scanner(System.in);
		
		System.out.print("Nhap ten sach: ");
		this.TenSach=n.nextLine();
		System.out.print("Nhap ten tac gia: ");
		this.TacGia=n.nextLine();
		System.out.print("Nhap ngay xuat ban: ");
		this.NgayXuatBan=n.nextLine();
		System.out.print("Nhap so luong mua: ");
		this.SoLuong=n.nextInt();
		System.out.print("Nhap gia sach: ");
		this.GiaBan=n.nextFloat();
	}
	public void WriteList(int n)
	{
		Sach s= new Sach();
		for(int i=0;i<n;i++)
		{
			System.out.print("Nhap thong tin sach thu: "+(i+1)+"\n");
			s.Input();
			System.out.print("\n");
		}
		TaiLieuGiangDay tl=new TaiLieuGiangDay();
		System.out.print("Nhap so luong tai lieu giang day: \n");
		int p; Scanner q = new Scanner(System.in);; p=q.nextInt();
		for(int i=0;i<n;i++)
		{
			System.out.print("Nhap thong tin tai lieu thu: "+(i+1)+"\n");
			tl.InPut();;
			System.out.print("\n");
		}
	}
	public void ReadList(int n)
	{	
		Sach s= new Sach(); TaiLieuGiangDay tl=new TaiLieuGiangDay();
		System.out.print("----------Thong tin danh sach----------");
		for(int i=0;i<n;i++)
		{
			System.out.print("Thong tin sach thu "+(i+1)+"\n");
			s.Output();
			System.out.print("\n");
		}
		for(int j=0;j<n;j++)
		{
			System.out.print("Thong tin tai lieu thu "+(j+1)+"\n");
			tl.OutPut();
			System.out.print("\n");
		}
		float bill =s.ThanhToan()+tl.ThanhToan();
		System.out.print("Don Hang Cua Ban Co Gia: "+bill+"\n");
	}
	public float ThanhToan()
	{
		float bill;
		bill=this.getSoLuong()*this.getGiaBan();
		return bill;
	}
	public void Output()
	{
		Sach b = new Sach();
		System.out.print("Ten Sach: "+this.getTenSach()+"\tTen Tac Gia: "+this.getTacGia()+"\t"+this.NgayXuatBan+"\t"+this.getGiaBan());
	}
	public static void main(String[] args)
	{
		Sach b = new Sach(); TaiLieuGiangDay tl =new TaiLieuGiangDay();
		System.out.print("Nhap so luong sach: \n");
		int n; Scanner x = new Scanner(System.in);; n=x.nextInt();
		b.WriteList(n);
		System.out.print("------------------------------------");
		b.ReadList(n);
	}
	
	
	
}
