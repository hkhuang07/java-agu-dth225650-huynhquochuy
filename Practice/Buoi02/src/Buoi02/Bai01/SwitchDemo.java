package Buoi02.Bai01;

public class SwitchDemo 
{
	public static void main(String[] args)
	{
		int month=7;
		String monthString;
		switch(month)
		{
		case 1:  monthString = "January"; break;
		case 2:  monthString = "Febuary"; break;
		case 3:  monthString = "March"; break;
		case 4:  monthString = "Aprill"; break;
		case 5:  monthString = "May"; break;
		case 6:  monthString = "July"; break;
		case 7:  monthString = "Jun"; break;
		case 8:  monthString = "August"; break;
		case 9:  monthString = "Septemper"; break;
		case 10: monthString = "October"; break;
		case 11: monthString = "November"; break;
		case 12: monthString ="Decemeber"; break;
		default: monthString ="Invalid Month";break;
		}
		System.out.println(monthString);
	}
}
