package Buoi11;

public class ListKH 
{
	KhachHang kh[]= new KhachHang[100];
	private int CountKH=0, sum1=0, sum2=0,dem=0;
	public void ListGD()
	{	
		CountKH=0;
		for(int i=0;i<100;i++)
		{
			kh[i] = new KhachHang();
		}
	}
	public void AddList(int tmp)
	{
		if(CountKH>100)
			System.out.print("Full Memories!");
		else
		{
			if(tmp==1)
			{
				kh[CountKH]= new KhachHangVietNam();
				KhachHangVietNam vn = new KhachHangVietNam();
				vn.Input();
				vn.getThanhTien();
				kh[CountKH] = vn;
				sum1+=vn.SoLuong;
			}
			if(tmp==2)
			{
				kh[CountKH]= new KhachHangNuocNgoai();
				KhachHangNuocNgoai nn= new KhachHangNuocNgoai();
				nn.Input();
				nn.getThanhTien();
				kh[CountKH]=nn;
				sum2+=nn.SoLuong;
			}
			CountKH++;
		}
	}
	public void ReadList()
	{
		for(int i=0;i<CountKH;i++)
		{
			System.out.print("Khach Hang Thu "+(i+1)+" :\n");
			System.out.print(kh[i].Output());
		}
	}
	public void Sum()
	{
		System.out.print("Tong So Luong Khach Hang Viet Nam: "+sum1+"\n");
		System.out.print("Tong So Luong Khach Hang Nuoc Ngoai: "+sum2+"\n");
	}
	public void TThuThap()
	{	double min=0;
		for(int j=0;j<CountKH;j++)
		{	if(kh[j].SoLuong<min)
			{	
				min=kh[j].SoLuong;
				System.out.print(kh[j].Output());
			}	
		}
	}
	public void TTienCao()
	{	double max=0;
		for(int i=0;i<CountKH;i++)
		{	if(kh[i].ThanhTien>max)
			{	
				max=kh[i].ThanhTien;
				System.out.print(kh[i].Output());
			}	
		}	
	}
	
}
