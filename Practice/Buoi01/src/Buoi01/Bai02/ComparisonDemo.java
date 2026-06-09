package Buoi01.Bai02;
public class ComparisonDemo 
{
	public static void main(String[] a)
	{
		int value1=1;
		int value2=2;
		System.out.println("value1 == value2: " + (value1 == value2) );
		System.out.println("value1 != value2: " + (value1 != value2) );
		System.out.println("value1 > value2: " + (value1 > value2) );
		System.out.println("value1 < value2: " + (value1 < value2) );
		System.out.println("value1 <= value2: " + (value1 <= value2) );
		System.out.println("(value1 <= value2) && (value1 == value2): " +((value1 <= value2)&&(value1 == value2)) );
		System.out.println("(value1 <= value2) || (value1 == value2): " +((value1 <= value2)||(value1 == value2)) );
	}
}