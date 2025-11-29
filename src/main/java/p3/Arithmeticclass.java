package p3;

public abstract class Arithmeticclass implements ArithmeticInterface {
	int n1;
	int n2;
	int n3;
	@Override
	public void setData(int n1, int n2) {
		// TODO Auto-generated method stub
		this.n1=n1;
		this.n2=n2;
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println(n3);
	}

}
