package p8;

public class Demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Temp1<Integer>obj=new Temp1();
			obj.setData(100, 200);
			obj.display();
			
			Temp1<String>obj1=new Temp1();
			obj1.setData("hello","hi");
			obj1.display();
			
			Temp2<Integer,String>obj2=new Temp2();
			obj2.setData(123,"hi");
			obj2.display();
			
	}

}
class Temp1 <T>{
	T a,b;
	public void setData(T x,T y) {
		a=x;
		b=y;
	}
	public void display()
	{
		System.out.println(a+" "+b);
	}
}

class Temp2 <T1,T2>{
	T1 a;
	T2 b;
	public void setData(T1 x,T2 y) {
		a=x;
		b=y;
	}
	public void display()
	{
		System.out.println(a+" "+b);
	}
}