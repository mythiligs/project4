package Example;

public class Player2 extends Thread{
	Game ob;
	public Player2(Game ob)
	{
		this.ob=ob;
	}
	public void run() {
		
			try {
				ob.f1();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			
		}
	}
}
