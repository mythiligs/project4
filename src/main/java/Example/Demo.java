package Example;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import p1.Read;

public class Demo {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		try {
			Date dt=new Date();
			System.out.println(dt);
			SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MMM-dd");
			System.out.println(sdf.format(dt));
			System.out.println("enter date");
			dt=sdf.parse(Read.sc.nextLine());
			System.out.println(sdf.format(dt));
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}

}
