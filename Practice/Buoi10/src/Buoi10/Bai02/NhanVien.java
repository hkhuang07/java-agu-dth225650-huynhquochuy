package Buoi10.Bai02;
import java.util.*;
public class NhanVien
	{
		protected String MS,HoTen,Email,SDT;	
		protected int Tuoi;
		protected float LCB = 200000;
		Scanner in = new Scanner(System.in);
		
		public String getMS() {
			return MS;
		}

		public void setMS(String mS) {
			MS = mS;
		}
		public String getHoTen() {
			return HoTen;
		}

		public void setHoTen(String hoTen) {
			HoTen = hoTen;
		}

		public String getEmail() {
			return Email;
		}

		public void setEmail(String email) {
			Email = email;
		}

		public String getSDT() {
			return SDT;
		}

		public void setSDT(String sDT) {
			SDT = sDT;
		}

		public int getTuoi() {
			return Tuoi;
		}
		
		public void setTuoi(int tuoi) {
			Tuoi = tuoi;
		}

		public float getLCB() {
			return LCB;
		}
		
		public void setLCB(float lCB) {
			LCB = lCB;
		}

		public Scanner getIn() {
			return in;
		}

		public void setIn(Scanner in) {
			this.in = in;
		}
		
		public NhanVien() {
			super();
		}
		
		public NhanVien(String mS, String hoTen, String email, String sDT, int tuoi, float lCB, Scanner in) 
		{
			super();
			MS = mS;
			HoTen = hoTen;
			Email = email;
			SDT = sDT;
			Tuoi = tuoi;
			LCB = lCB;
			this.in = in;
		}
		public void Input()
		{
			System.out.print(" Nhap Ma So Nhan Vien: ");
			MS=in.next();
			System.out.print(" Nhap Ho Ten Nhan Vien: ");
			HoTen=in.next();
			System.out.print(" Nhap Tuoi Nhan Vien: ");
			Tuoi=in.nextInt();
			System.out.print(" Nhap Email Nhan Vien: ");
			Email=in.next();
			System.out.print(" Nhap So Dien Thoai Nhan Vien: ");
			SDT=in.next();
		}
		public String Output()
		{
			return "Ma So: "+this.MS+"\nHo Ten: "+this.HoTen+"\nTuoi: "+this.Tuoi+"\nEmail: "+this.Email+"\nSo Dien Thoai: "+this.SDT+"\n";
		}


	}
