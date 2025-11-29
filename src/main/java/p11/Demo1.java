package p11;

import java.util.ArrayList;
import java.util.List;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//create a student dto and check the same
		//create a class that extends student dto and try with same class
		List<StudentDTO>l1=new ArrayList<>();
		l1.add(new StudentDTO(1,"ram"));
		l1.add(new StudentDTO(2,"mohan"));
		l1.add(new StudentDTO(3,"ramesh"));
		l1.add(new StudentDTO(4,"suresh"));
		Display ob=new Display();
		ob.f1(l1);
		
	}

}

class Display extends StudentDTO{
	public void f1(List<? super Display>ob) {
		ob.forEach(System.out::println);
	}
}

interface Display1{
	public void f2(List<? extends Object>ob1);
}
