package Buoi03.Bai02;
import java.util.Scanner;
public class IfDemo 
{
	public int InPut()
	{
		Scanner n = new Scanner(System.in);
		int t=n.nextInt();
		return t;
	}
	public static void main(String[] arr)
	{
		IfDemo so = new IfDemo();
		System.out.println("Nhap so can doc: ");
		int x=so.InPut();
		if(x==1)
			System.out.println("Day la so 1");
			else if(x==2)
				System.out.println("Day la so 2");
				else if(x==3)
					System.out.println("Day la so 1");
					else if(x==4)
						System.out.println("Day la so 4");
							else if(x==5)
								System.out.println("Day la so 5");
									else if(x==6)
										System.out.println("Day la so 6");
											else if(x==7)
												System.out.println("Day la so 7");
													else if(x==8)
														System.out.println("Day la so 8");
															else if(x==9)
															System.out.println("Day la so 9");
		else
			{System.out.println("Du lieu ban nhap khong hop le");}
	}
}