package Buoi9;

public class ListTS {
ThiSinh TS[] = new ThiSinh[100];
public int countTS,sum=0;
protected ListTS(){
	countTS=0;
	for(int i=1;i<100;i++)
	{
		TS[i]=new ThiSinh();
	}
}
public void addTS(int tmp){
	if(countTS>100)
		System.out.print("Danh sach day");
	else
		{if(tmp==1)
			{
			TS[countTS]=new ThiSinhChuyenLy();
	        ThiSinhChuyenLy CL = new ThiSinhChuyenLy();
	        CL.Nhap();
	        CL.Tinhdiem();
	        TS[countTS]=CL;
			}
			if(tmp==2)
			{
			TS[countTS]=new ThiSinhChuyenHoa();
			ThiSinhChuyenHoa  CH = new ThiSinhChuyenHoa();
			CH.Nhap();
			CH.Tinhdiem();
			TS[countTS]=CH;
			}
	sum++;
	countTS++;
		}
}
public void Xuat()
{
	for(int i=0;i<sum;i++)
	{
		System.out.println(TS[i].Xuat());
}
}


}
