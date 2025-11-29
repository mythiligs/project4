package Example;

public class Demo1 {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		THreads th1=new THreads("hi",15);
		THreads th2=new THreads("yes",12);
		THreads th3=new THreads("hello",11);
		th1.start();
		th2.start();
		th3.start();
		
		th1.join();
		th2.join();
		th2.join();
		
	}

}
