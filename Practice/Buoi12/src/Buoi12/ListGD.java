package Buoi12;
import java.util.*;
public class ListGD 
{
	NhaDat ND[]=new NhaDat[100];
	public int countND=0, sum=0;
	GiaoDichDat D[]= new GiaoDichDat[100];
	public int count1=0;
	public ListGD()
	{
		super();
		for(int i=0;i<100;i++)
		{
			ND[i]=new NhaDat();
			D[i]= new GiaoDichDat();
		}
	}
	public void AddList(int tmp)
	{
		if(countND>100)
			System.out.print("Full List!!!");
		else
		{
			if(tmp==1)
			{
				ND[countND]= new GiaoDichDat();
				GiaoDichDat gdd = new GiaoDichDat();
				gdd.Input();
				ND[countND]= gdd;
				D[countND]= gdd;
				count1++;
			}
			if(tmp==2)
			{
				ND[countND]= new GiaoDichNha();
				GiaoDichNha gdn = new GiaoDichNha();
				gdn.Input();
				ND[countND]=gdn;
			}
			countND++;
			sum++;
		}
		
	}
	public void Output()
	{
		for(int i=0;i<countND;i++)
		{
			System.out.printf("Giao Dich Thu "+(i+1)+": \n"); 
			System.out.printf(D[i].Output());
			System.out.print("\n");
		}
	}
	public void Search()
	{
		Scanner x = new Scanner(System.in);
		System.out.print("Nhap Loai Dat Can Tim: "); 
		String a;
		a=x.next();
		a.toLowerCase();
		for(int i=0;i<count1;i++)
		{
			if(D[i].getLoaiDat().matches(a))
			{
				D[i].Output();
			}
		}	
	}
}
