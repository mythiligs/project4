package p1;

public class Addition {
	int n1,n2,n3;
	public void readData()
	{
		n1=Read.sc.nextInt();
		n2=Read.sc.nextInt();
		//System.out.println();
	}
	public void setData(int n1,int n2)
	{
		this.n1=n1;
		this.n2=n2;
	}
	public void compute()
	{
		this.n3=n1+n2;
	}
	public void display()
	{
		System.out.println(n3);
	}
}
