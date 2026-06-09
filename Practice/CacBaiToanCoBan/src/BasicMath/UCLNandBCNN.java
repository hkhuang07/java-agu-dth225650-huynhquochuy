package BasicMath;
import java.util.Scanner; 
public class UCLNandBCNN
{		
	public int Nhapso()
	{	int n;
		Scanner x1 = new Scanner(System.in);	
		n=x1.nextInt();
		return n;
	}
	
	public int UCLN(int a,int b)
	{
		int ucln=0;
		for(int i=2;(i<=a)&&(i<=b);i++)
		{
			if((a%i==0)&&(b%i==0))
			{
				ucln=i;
			}
		}
		return ucln  ;
	}
	
	public int BCNN(int a, int b)
	{
		int bcnn=((a*b)/UCLN(a,b));
		return bcnn;
	}
	
	public static void main(String[] arr)
	{
		UCLNandBCNN so = new UCLNandBCNN();
		
	    System.out.println("Nhap so dau tien");
		int s1=so.Nhapso();
		System.out.println("Nhap so tiep theo");
		int s2=so.Nhapso();
		
		int ucln= so.UCLN(s1, s2);
		int bcnn= so.BCNN(s1, s2);
		
		System.out.println("Boi cung nho nhat cua hai so la " + bcnn );
		System.out.println("Uoc chung lon nhat cua hai so la "+  ucln);
		System.out.println("------THE END------");
	}

}