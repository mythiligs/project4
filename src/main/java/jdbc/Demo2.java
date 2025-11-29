package jdbc;

import p2.Arithmetic;

public class Demo2 {
	public static void main(String[] args) {
		Arithmetic obj=ArithmeticFactory.f1(0);
		obj.setData(1, 3);
		obj.cal();
		obj.display();
	}
}
