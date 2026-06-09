package Buoi9;
import java.util.Scanner;
public class ThiSinhChuyenHoa extends ThiSinh
{
	private static Object diemHoa;
	private float Diemhoa;
	
	public float getDiemhoa() {
		return Diemhoa;
	}
	
	public void setDiemly(float diemhoa) {
		Diemhoa = diemhoa;
	}
	public ThiSinhChuyenHoa()
	{
		super();
		this.Diemhoa=0;
	}
	
	public ThiSinhChuyenHoa(String sBD,String hoten,String namsinh,String diachi,float diemvan,float diemtoan,float diemanh)
	{
		super();
		this.Diemhoa=Diemhoa;
	}
	
	public void Nhap(){
		
		Scanner in = new Scanner(System.in);
		super.Nhap();
		System.out.println("Diem ly:");
		Diemhoa=in.nextFloat();
	}
	public float Tinhdiem(){
		return super.Tinhdiem()+(this.getDiemhoa()*2);
	}
	public String Xuat()
	{
		return super.Xuat()+"\tDiem hoa:"+Diemhoa+"\tTong diem:"+Tinhdiem();
	}

}