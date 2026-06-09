package Buoi03.Bai02;
import java.util.*;
public class SwitchDemo 
{
	public int InPut()
	{
		Scanner so = new Scanner(System.in);
		int b=so.nextInt();
		return b;
	}
	
	public static void main(String[] arr)
	{
		SwitchDemo x = new SwitchDemo();
		System.out.println("Nhap mo so tu 0 - 9 ");
		int b=x.InPut();
		switch(b)
		{	case 0: System.out.println("Day la so 0");break;
		 	case 1: System.out.println("Day la so 1");break;
		 	case 2: System.out.println("Day la so 2");break;
		 	case 3: System.out.println("Day la so 3");break;
		 	case 4: System.out.println("Day la so 4");break;
		 	case 5: System.out.println("Day la so 5");break;
		 	case 6: System.out.println("Day la so 6");break;
		 	case 7: System.out.println("Day la so 7");break;
		 	case 8: System.out.println("Day la so 8");break;
		 	case 9: System.out.println("Day la so 9");break;
		 	default: System.out.println("I  don't know what you input");break;	
		}		
	}
	
}