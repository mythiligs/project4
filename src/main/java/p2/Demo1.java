package p2;

import p1.Read;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Arithmetic ob[]=new Arithmetic[4];
		ob[0]=new Add();
		ob[1]=new Sub();
		ob[2]=new Multiplication();
		ob[3]=new Division();
		int ch=Read.sc.nextInt();
		ob[ch-1].setData(5, 2);
		ob[ch-1].cal();
		ob[ch-1].display();
	}

}
