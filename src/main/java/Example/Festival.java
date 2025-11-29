package Example;

import java.time.LocalDate;

public class Festival {
	LocalDate l;
	public Festival()
	{
		l=LocalDate.now();
	}
	public void setData(String dt)throws Exception
	{
		this.l=LocalDate.of(Integer.parseInt(dt.substring(0,4)), Integer.parseInt(dt.substring(5,7)), Integer.parseInt(dt.substring(8,10)));
	}
	public void display()
	{
		System.out.println(l);
	}
	public void ramcal()
	{
		int days=(int)(12*29.5);
		for(int i=0;i<12;i++) {
			l.plusDays(days);
			display();
		}
	}
}
