package Example;

public class Demothread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Game ob=new Game();
		Player1 p1=new Player1(ob);
		Player2 p2=new Player2(ob);
		p1.start();
		p2.start();
		
	}

}
