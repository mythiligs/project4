package p2;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arithmetic obj=new Add();
		obj.setData(5, 2);
		obj.cal();
		obj.display();
		
		obj=new Sub();
		obj.setData(5, 2);
		obj.cal();
		obj.display();
		
		Add2 obj1=new Add2();
		obj1.ob.setData(5, 2);
		obj1.cal();
		obj1.display();
	}

}
