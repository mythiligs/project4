package p10;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Vector;
import java.util.stream.Collectors;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> li=new ArrayList<>();
		li.add(1);
		li.add(6);
		li.add(9);
		for(int i=0;i<li.size();i++)
		{
			System.out.println(li.get(i));
		}
		for(Integer a:li)
		{
			System.out.println(a);
		}
		li.forEach((x)->{System.out.println(x+" ");});
		System.out.println("....");
		li.forEach(System.out::println);
		
		System.out.println(".........................");
		Vector<Integer>ve=new Vector<>();
		ve.add(100);
		ve.add(200);
		ve.add(300);
		System.out.println(ve);
		
		
		List<Employee>l1=new ArrayList<>();
		l1.add(new Employee(1,"ram"));
		l1.add(new Employee(2,"suhan"));
		l1.add(new Employee(3,"manoj"));
		l1.add(new Employee(4,"mahila"));
		l1.add(new Employee(5,"james"));
		//System.out.println(l1);
		
		for(Employee emp:l1) {
			System.out.println(emp.getEmpid()+" "+emp.getEmpname());
		}
		l1.stream().map((ob)->(ob.getEmpname())).forEach(System.out::println);
		l1.stream().filter((ob)->(ob.getEmpname().charAt(0)=='m')).map((ob)->(ob.getEmpname())).forEach(System.out::println);
		
		//regex
		l1.stream().filter((ob)->(ob.getEmpname().matches("[Rr].*"))).map((ob)->(ob.getEmpname())).forEach(System.out::println);
		
		//count
		System.out.println("................");
		int c=(int)l1.stream().filter((ob)->(ob.getEmpname().charAt(0)=='m')).count();
		System.out.println(c);
		
		
		//create a separate arraylist of employee whos name is b/w A to M
		System.out.println("..................");
		List<Employee>obj1=l1.stream().filter((ob)->(ob.getEmpname().matches("[A-Ma-m].*"))).collect(Collectors.toList());
		System.out.println(obj1);
		
		System.out.println("..................");
		
		Collections.sort(l1,(x,y)->(x.getEmpname().compareTo(y.getEmpname())));

	}

}
