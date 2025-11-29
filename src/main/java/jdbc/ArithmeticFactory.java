package jdbc;

import p2.Add;
import p2.Arithmetic;
import p2.Division;
import p2.Multiplication;
import p2.Sub;
import p3.Arithmeticclass;

public class ArithmeticFactory {
	private static Arithmetic[]arr=new Arithmetic[] {new Add(),new Sub(),new Multiplication(),new Division()};
	public static Arithmetic f1(int i)
	{
		return arr[i];
	}
}
