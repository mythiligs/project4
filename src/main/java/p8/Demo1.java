package p8;

import java.util.function.Predicate;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IsMath obj=(x,y)->(x+y);
		IsMath obj1=(x,y)->{
			int z=x-y;
			return z;
		};
		IsMath obj2=(x,y)->{
			int z=x*y;
			return z;
		};
		IsMath obj3=(x,y)->{
			int z=x/y;
			return z;
		};
		System.out.println(obj.cal(10, 20));
		System.out.println(obj1.cal(50, 40));
		f1((x,y)->(x/y),10,2);
		f1((x,y)->(x*y),10,2);
	}
	public static void f1(IsMath obj,int a,int b)
	{
		System.out.println(obj.cal(a, b));
		
	}
	/*Predicate <Integer>isEven=i->i%2==0;
	System.out.println(isEven(4));
	*/
}
@FunctionalInterface
interface IsMath
{
	public int cal(int a,int b);
}
