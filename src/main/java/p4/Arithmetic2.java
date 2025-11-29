package p4;

import p3.ArithmeticInterface;

public abstract class Arithmetic2 implements Arihmetic2Interface{
	//call by reference
	AddDTO ob;
	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println(ob.getN3());
	}

	@Override
	public void setData(AddDTO ob) {
		// TODO Auto-generated method stub
		this.ob=ob;
		
	}

}
