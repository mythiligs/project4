package p1;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		for(String x:args) {
			sum+=Integer.parseInt(x);
		}
		System.out.println(sum);
	}

}
