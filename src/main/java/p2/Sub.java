package p2;

public class Sub extends Arithmetic{
	public void cal()
	{
		this.n3=Math.abs(n1-n2);
	}
	public void display()
	{
		System.out.println("substraction: "+ n3);
	}
}
