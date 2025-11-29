package p10;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<Employee>s=new HashSet();
		s.add(new Employee(1,"ram"));
		s.add(new Employee(2,"suhan"));
		s.add(new Employee(3,"manoj"));
		s.add(new Employee(4,"mahila"));
		s.add(new Employee(5,"james"));
		s.addAll(Arrays.asList(new Employee(6,"josh")));
		s.addAll(Arrays.asList(new Employee(7,"rahul")));
		
		
	}

}
