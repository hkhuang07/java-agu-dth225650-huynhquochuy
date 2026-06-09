package Buoi10.Bai01;

public class ListKH 
{
	KhachHang KH[]=new KhachHang[100];
	public int countKH, sum=0;
	protected ListKH()
	{
		countKH=0;
		for(int i =1;i<100;i++)
		{
			KH[i]=new KhachHang();
		}
	}
	public void addKH(int tmp)
	{
		if(countKH>100)
			System.out.print("Danh Sach Day!");
		else
		{
			if(tmp==1)
			{
				KH[countKH]=new KhachHangVietNam();
				KhachHangVietNam VN = new KhachHangVietNam();
				VN.Input();
				VN.ThanhTien();
				KH[countKH]=VN;
			}
			if(tmp==2)
			{
				KH[countKH]=new KhachHangNuocNgoai();
				KhachHangNuocNgoai NN= new KhachHangNuocNgoai();
				NN.Input();
				NN.ThanhTien();
				KH[countKH]=NN;
			}
			sum++;
			countKH++;
		}
	}
	public void Output()
	{
		for(int i=0;i<sum;i++) 
		{
			System.out.print(KH[i].Output());		
		}
	}
}
