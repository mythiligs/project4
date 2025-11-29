package Example;

public class THreads extends Thread{
	String n1;
	int m;
	public THreads()
	{
		n1="clock";
		m=10;
	}
	public THreads(String n1,int m)
	{
		this.m=m;
		this.n1=n1;
	}
	public void run()
	{
		for(int i=0;i<m;i++) {
			System.out.println(n1+"..."+i);
		}
		try {
			sleep(100);
		}catch(InterruptedException e)
		{
			e.printStackTrace();
		}
	}
}
