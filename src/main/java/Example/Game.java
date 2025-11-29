package Example;

public class Game {
	public synchronized void f1() throws Exception
	{
		notify();
		System.out.println("Tik - ");
		wait();
	}
	public synchronized void f2() throws Exception
	{
		notify();
		System.out.println("Tok - ");
		wait();
	}
}
