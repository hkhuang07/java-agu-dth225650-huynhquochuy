package Buoi03.Bai05;

import java.util.*;
public class TinhTongDV 
{		
		public int Input()
		 {
			 Scanner b = new Scanner(System.in);
			 int t=b.nextInt();
			 return t;
		 }
		 
		public int TinhTong(int n)
		{	int tong=0, sodu;
			while(n>0)
			{
				sodu=n%10;
				n=n/10;
				tong=tong+sodu;
			}
			return tong;
		}
		
		 public static void main(String[] arr)
		 {
			 TinhTongDV so = new TinhTongDV();
			 System.out.println("Nhap so can tinh: ");
			 int n=so.Input();
			 int i;
			 i=so.TinhTong(n);
			 System.out.print("Tong la: "+i);
		 }
}